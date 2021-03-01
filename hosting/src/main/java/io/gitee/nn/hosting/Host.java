package io.gitee.nn.hosting;

import io.gitee.nn.hosting.abstractions.IHostBuilder;

public class Host {
    public static IHostBuilder CreateDefaultBuilder() {
        return CreateDefaultBuilder(null);
    }

    public static IHostBuilder CreateDefaultBuilder(String[] args) {
        HostBuilder builder = new HostBuilder();
        builder.ConfigureHostConfiguration(config -> {
        });
        builder.ConfigureAppConfiguration((hostingContext, config) -> {
        });
        return builder;
    }
}
