package io.gitee.nn.hosting.abstractions;

import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;

import java.util.concurrent.CompletableFuture;

public interface IHost {
    IServiceProvider getServices();

    CompletableFuture<?> StartAsync();

    CompletableFuture<?> StopAsync();
}
