package io.gitee.nn.dependencyinjection.abstractions;

import io.gitee.nn.system.ArgumentNullException;

import java.util.List;

public class ServiceProviderServiceExtensions {
    public static <T> T GetService(IServiceProvider provider, Class<T> serviceType) {
        return provider.GetService(serviceType);
    }

    public static <T> T GetRequiredService(IServiceProvider provider, Class<T> serviceType) {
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

    public static <T> List<T> GetRequiredService(IServiceProvider provider, Class<? extends List> serviceType, Class<T> itemType) {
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

    public static <TService> List<TService> GetServices(IServiceProvider provider, Class<? extends List> servicesType, Class<TService> itemType) {
        if (provider == null) {
            throw new ArgumentNullException("provider");
        }

        return ServiceProviderServiceExtensions.GetRequiredService(provider, servicesType, itemType);
    }

    public static IServiceScope CreateScope(IServiceProvider provider) {
        return ServiceProviderServiceExtensions.GetRequiredService(provider, IServiceScopeFactory.class).CreateScope();
    }
}
