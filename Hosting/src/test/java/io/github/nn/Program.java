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
                .ConfigureServices((context, services) -> {
                    ServiceCollectionServiceExtensions.AddSingleton(services, MainView.class);
                    ServiceCollectionServiceExtensions.AddSingleton(services, MainScene.class);
                    ServiceCollectionServiceExtensions.AddSingleton(services, MainApp.class, MainApp.class);
                    ServiceCollectionServiceExtensions.AddSingleton(services, IHostedService.class, JavaFxHostedService.class);
                });
    }
}
