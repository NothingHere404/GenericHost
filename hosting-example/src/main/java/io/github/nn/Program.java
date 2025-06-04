package io.github.nn;

import io.gitee.nn.dependencyinjection.extensions.ServiceCollectionServiceExtensions;
import io.gitee.nn.hosting.Host;
import io.gitee.nn.hosting.abstractions.IHost;
import io.gitee.nn.hosting.abstractions.IHostBuilder;
import io.github.nn.gui.*;
import io.github.nn.web.TomcatHostedService;
import io.github.nn.web.TomcatOption;

import java.util.concurrent.ExecutionException;

public class Program {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        IHost host = CreateHostBuilder(args).Build();
        host.Run();
    }

    private static IHostBuilder CreateHostBuilder(String[] args) {
        return Host.CreateDefaultBuilder()
                .ConfigureHostConfiguration(config -> {

                })
                .ConfigureAppConfiguration((context, config) -> {

                })
                .ConfigureServices((context, services) -> ServiceCollectionServiceExtensions.withServices(services)
                        .AddSingleton(MainView.class)
                        .AddSingleton(MainApp.class)
                        .AddSingleton(JavaFxHostOption.class)
                        .AddSingleton(TomcatOption.class)
                        .AddSingleton(JavaFxHostedService.class)
                        .AddSingleton(TomcatHostedService.class)
                );
    }
}
