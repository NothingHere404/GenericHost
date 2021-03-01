package io.github.nn;

import io.gitee.nn.hosting.abstractions.IHostedService;
import javafx.application.Application;

import java.util.concurrent.CompletableFuture;

public class JavaFxHostedService implements IHostedService {
    @Override
    public CompletableFuture<Void> StartAsync() {
        return CompletableFuture.runAsync(() -> {
            System.setProperty("jdk.gtk.version", "2");
            Application.launch(MainApp.class);
        });
    }

    @Override
    public CompletableFuture<Void> StopAsync() {
        return CompletableFuture.completedFuture(null);
    }
}
