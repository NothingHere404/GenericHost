package io.github.nn;

import io.gitee.nn.hosting.abstractions.IHostedService;
import javafx.application.Application;

import java.util.concurrent.CompletableFuture;

public class JavaFxHostedService implements IHostedService {
    private final IOption<JavaFxHostOption> option;

    public JavaFxHostedService(IOption<JavaFxHostOption> option) {
        this.option = option;
    }

    @Override
    public CompletableFuture<Void> StartAsync() {
        System.out.println(option.getValue());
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
