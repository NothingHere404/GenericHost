package io.github.nn;

import io.gitee.nn.hosting.abstractions.IHost;
import io.gitee.nn.hosting.abstractions.IHostedService;

import java.util.concurrent.CompletableFuture;

public class JavaFxHostedService implements IHostedService {
    private final IOption<JavaFxHostOption> option;

    private final MainApp mainApp;
    private final IHost host;

    public JavaFxHostedService(IOption<JavaFxHostOption> option, MainApp mainApp, IHost host) {
        this.option = option;
        this.mainApp = mainApp;
        this.host = host;
    }

    @Override
    public CompletableFuture<Void> StartAsync() {
        System.out.println(option.getValue());
        return CompletableFuture.runAsync(() -> {
            System.setProperty("jdk.gtk.version", "2");
            mainApp.addOnClose(()->{
                host.StopAsync();
            });
            mainApp.Run();
        });
    }

    @Override
    public CompletableFuture<Void> StopAsync() {
        return CompletableFuture.completedFuture(null);
    }
}
