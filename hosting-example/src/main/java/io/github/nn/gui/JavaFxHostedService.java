package io.github.nn.gui;

import io.gitee.nn.hosting.abstractions.IHost;
import io.gitee.nn.hosting.abstractions.IHostedService;
import io.github.nn.IOption;

import java.util.concurrent.CompletableFuture;

public class JavaFxHostedService implements IHostedService {
    private final JavaFxHostOption option;

    private final MainApp mainApp;
    private final IHost host;

    public JavaFxHostedService(IOption<JavaFxHostOption> option, MainApp mainApp, IHost host) {
        this.option = option.getValue();
        this.mainApp = mainApp;
        this.host = host;
    }

    @Override
    public CompletableFuture<Void> StartAsync() {
        System.out.println(option.getValue());
        return CompletableFuture.runAsync(() -> {
            System.setProperty("jdk.gtk.version", "2");
            mainApp.setHost(host);
            mainApp.Run();
        });
    }

    @Override
    public CompletableFuture<Void> StopAsync() {
        return CompletableFuture.completedFuture(null);
    }
}
