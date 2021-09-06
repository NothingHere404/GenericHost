package io.github.nn;

import io.gitee.nn.dependencyinjection.abstractions.extensions.ServiceCollectionServiceExtensions;
import io.gitee.nn.hosting.Host;
import io.gitee.nn.hosting.abstractions.IHost;
import io.gitee.nn.hosting.abstractions.IHostBuilder;
import io.gitee.nn.hosting.abstractions.IHostedService;

import java.util.concurrent.ExecutionException;

public class Program {
    public static IHost host;

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        host = CreateHostBuilder(args).Build();
        IHostExtensions
                .Run(host);
    }

    private static IHostBuilder CreateHostBuilder(String[] args) {
        return Host.CreateDefaultBuilder()
                .ConfigureHostConfiguration(builder -> {

                })
                .ConfigureAppConfiguration((context, builder) -> {

                })
                .ConfigureServices((context, services) -> ServiceCollectionServiceExtensions.withServices(services)
                        .AddSingleton(MainView.class)
                        .AddSingleton(MainScene.class)
                        .AddSingleton(MainApp.class, MainApp.class)
                        .AddSingleton(IOption.class, JavaFxHostOption.class)
                        .AddSingleton(IOption.class, TomcatOption.class)
                        .AddSingleton(IHostedService.class, JavaFxHostedService.class)
                        .AddSingleton(IHostedService.class, TomcatHostedService.class)
                );
    }
}
