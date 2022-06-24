package io.gitee.nn.hosting;

import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;
import io.gitee.nn.dependencyinjection.abstractions.ServiceProviderServiceExtensions;
import io.gitee.nn.hosting.abstractions.IHost;
import io.gitee.nn.hosting.abstractions.IHostedService;
import io.gitee.nn.system.ArgumentNullException;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

class HostImpl implements IHost {
    private final IServiceProvider services;
    private List<IHostedService> hostedServices;

    public HostImpl(IServiceProvider services) {
        if (services == null) throw new ArgumentNullException("services");
        this.services = services;

    }

    @Override
    public IServiceProvider getServices() {
        return services;
    }

    @Override
    public CompletableFuture<?> StartAsync() {
        return CompletableFuture.runAsync(() -> {
            hostedServices = ServiceProviderServiceExtensions.withProvider(services).GetServices(List.class, IHostedService.class);

            CompletableFuture<?>[] completableFutures = new CompletableFuture[hostedServices.size()];
            for (int i = 0; i < hostedServices.size(); i++) {
                completableFutures[i] = hostedServices.get(i).StartAsync();
            }

            try {
                CompletableFuture.allOf(completableFutures).get();
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    public CompletableFuture<?> StopAsync() {
        return CompletableFuture.runAsync(() -> {
            CompletableFuture<?>[] completableFutures = new CompletableFuture[hostedServices.size()];
            for (int i = 0; i < hostedServices.size(); i++) {
                completableFutures[i] = hostedServices.get(i).StopAsync();
            }

            try {
                CompletableFuture.allOf(completableFutures).get();
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    public void Run() throws ExecutionException, InterruptedException {
        StartAsync().get();
    }
}
