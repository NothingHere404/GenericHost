package io.gitee.nn.hosting.abstractions;


import java.util.concurrent.CompletableFuture;

public interface IHostedService {
    CompletableFuture<?> StartAsync();

    CompletableFuture<?> StopAsync();
}
