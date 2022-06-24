package io.gitee.nn.hosting.abstractions;

import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public interface IHost {
    IServiceProvider getServices();

    CompletableFuture<?> StartAsync();

    CompletableFuture<?> StopAsync();

    void Run() throws ExecutionException, InterruptedException;
}
