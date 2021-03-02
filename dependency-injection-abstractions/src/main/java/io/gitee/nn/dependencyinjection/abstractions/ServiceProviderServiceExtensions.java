package io.gitee.nn.dependencyinjection.abstractions;

import io.gitee.nn.system.ArgumentNullException;

import java.util.List;

public class ServiceProviderServiceExtensions {
    private final IServiceProvider provider;

    private ServiceProviderServiceExtensions(IServiceProvider serviceProvider) {
        this.provider = serviceProvider;
    }

    public static ServiceProviderServiceExtensions withProvider(IServiceProvider serviceProvider) {
        return new ServiceProviderServiceExtensions(serviceProvider);
    }

    public <T> T GetService(Class<T> serviceType) {
        return provider.GetService(serviceType);
    }

    public <T> T GetRequiredService(Class<T> serviceType) {
        if (provider == null) {
            throw new ArgumentNullException("provider");
        }

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }

        if (provider instanceof ISupportRequiredService) {
            ISupportRequiredService requiredServiceSupportingProvider = (ISupportRequiredService) provider;
            return requiredServiceSupportingProvider.GetRequiredService(serviceType);
        }

        T service = provider.GetService(serviceType);
        if (service == null) {
            throw new RuntimeException(String.format("NoServiceRegistered:{%s}", serviceType));
        }

        return service;
    }

    public <T> List<T> GetRequiredService(Class<? extends List> serviceType, Class<T> itemType) {
        if (provider == null) {
            throw new ArgumentNullException("provider");
        }

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }

        if (provider instanceof ISupportRequiredService) {
            ISupportRequiredService requiredServiceSupportingProvider = (ISupportRequiredService) provider;
            return requiredServiceSupportingProvider.GetRequiredService(serviceType, itemType);
        }

        List<T> service = provider.GetService(serviceType, itemType);
        if (service == null) {
            throw new RuntimeException(String.format("NoServiceRegistered:{%s}", serviceType));
        }

        return service;
    }

    public <TService> List<TService> GetServices(Class<? extends List> servicesType, Class<TService> itemType) {
        if (provider == null) {
            throw new ArgumentNullException("provider");
        }

        return GetRequiredService(servicesType, itemType);
    }

    public IServiceScope CreateScope() {
        return GetRequiredService( IServiceScopeFactory.class).CreateScope();
    }
}
