package io.github.nn;

import io.gitee.nn.hosting.abstractions.IHostedService;

import java.util.concurrent.CompletableFuture;

public class TomcatHostedService implements IHostedService {
    private final IOption<TomcatOption> option;

    public TomcatHostedService(IOption<TomcatOption> option) {
        this.option = option;
    }

    @Override
    public CompletableFuture<Void> StartAsync() {
        return CompletableFuture.runAsync(() -> {

        });
    }

    @Override
    public CompletableFuture<Void> StopAsync() {
        return CompletableFuture.completedFuture(null);
    }
}
