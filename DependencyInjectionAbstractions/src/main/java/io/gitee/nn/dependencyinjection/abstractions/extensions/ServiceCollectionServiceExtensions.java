package io.gitee.nn.dependencyinjection.abstractions.extensions;

import io.gitee.nn.dependencyinjection.abstractions.*;
import io.gitee.nn.system.ArgumentNullException;

import java.util.function.Function;

public class ServiceCollectionServiceExtensions {
    public static <TService, TImplementation extends TService> IServiceCollection AddTransient(
            IServiceCollection services,
            Class<TService> serviceType,
            Class<TImplementation> implementationType
    ) {
        if (services == null) {
            throw new ArgumentNullException("services");
        }

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }

        if (implementationType == null) {
            throw new ArgumentNullException("implementationType");
        }

        return Add(services, serviceType, implementationType, ServiceLifetime.Transient);
    }

    public static <TService> IServiceCollection AddTransient(
            IServiceCollection services,
            Class<TService> serviceType,
            Function<IServiceProvider, Object> implementationFactory
    ) {
        if (services == null) {
            throw new ArgumentNullException("services");
        }

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }

        if (implementationFactory == null) {
            throw new ArgumentNullException("implementationFactory");
        }

        return Add(services, serviceType, implementationFactory, ServiceLifetime.Transient);
    }

    public static <TService> IServiceCollection AddTransient(
            IServiceCollection services,
            Class<TService> serviceType
    ) {
        if (services == null) {
            throw new ArgumentNullException("services");
        }

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }

        return ServiceCollectionServiceExtensions.AddTransient(services, serviceType, serviceType);
    }

    public static <TService, TImplementation extends TService > IServiceCollection AddScoped(
            IServiceCollection services,
            Class<TService> serviceType,
            Class<TImplementation> implementationType
    ) {
        if (services == null) {
            throw new ArgumentNullException("services");
        }

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }

        if (implementationType == null) {
            throw new ArgumentNullException("implementationType");
        }

        return Add(services, serviceType, implementationType, ServiceLifetime.Scoped);
    }

    public static <TService> IServiceCollection AddScoped(
            IServiceCollection services,
            Class<TService> serviceType,
            Function<IServiceProvider, Object> implementationFactory
    ) {
        if (services == null) {
            throw new ArgumentNullException("services");
        }

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }

        if (implementationFactory == null) {
            throw new ArgumentNullException("implementationFactory");
        }

        return Add(services, serviceType, implementationFactory, ServiceLifetime.Scoped);
    }

    public static <TService> IServiceCollection AddScoped(
            IServiceCollection services,
            Class<TService> serviceType
    ) {
        if (services == null) {
            throw new ArgumentNullException(("services"));
        }

        if (serviceType == null) {
            throw new ArgumentNullException(("serviceType"));
        }

        return ServiceCollectionServiceExtensions.AddScoped(services, serviceType, serviceType);
    }

    public static <TService, TImplementation extends TService> IServiceCollection AddSingleton(
            IServiceCollection services,
            Class<TService> serviceType,
            Class<TImplementation> implementationType) {
        if (services == null) {
            throw new ArgumentNullException("services");
        }

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }

        if (implementationType == null) {
            throw new ArgumentNullException("implementationType");
        }

        return Add(services, serviceType, implementationType, ServiceLifetime.Singleton);
    }

    public static <TService> IServiceCollection AddSingleton(
            IServiceCollection services,
            Class<TService> serviceType,
            Function<IServiceProvider, TService> implementationFactory
    ) {
        if (services == null) {
            throw new ArgumentNullException("services");
        }

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }

        if (implementationFactory == null) {
            throw new ArgumentNullException("implementationFactory");
        }

        return Add(services, serviceType, implementationFactory, ServiceLifetime.Singleton);
    }

    public static <TService> IServiceCollection AddSingleton(
            IServiceCollection services,
            Class<TService> serviceType
    ) {
        if (services == null) {
            throw new ArgumentNullException(("services"));
        }

        if (serviceType == null) {
            throw new ArgumentNullException(("serviceType"));
        }

        return ServiceCollectionServiceExtensions.AddSingleton(services, serviceType, serviceType);
    }

    public static <TService> IServiceCollection AddSingleton(
            IServiceCollection services,
            Class<TService> serviceType,
            Object implementationInstance
    ) {
        if (services == null) {
            throw new ArgumentNullException(("services"));
        }

        if (serviceType == null) {
            throw new ArgumentNullException(("serviceType"));
        }

        if (implementationInstance == null) {
            throw new ArgumentNullException("implementationInstance");
        }

        ServiceDescriptor serviceDescriptor = new ServiceDescriptor(serviceType, implementationInstance);
        services.add(serviceDescriptor);
        return services;
    }

    private static <TService, TImplementation extends TService> IServiceCollection Add(
            IServiceCollection collection,
            Class<TService> serviceType,
            Class<TImplementation> implementationType,
            ServiceLifetime lifetime) {
        ServiceDescriptor descriptor = new ServiceDescriptor(serviceType, implementationType, lifetime);
        collection.add(descriptor);
        return collection;
    }

    private static <TService> IServiceCollection Add(
            IServiceCollection collection,
            Class<TService> serviceType,
            Function<IServiceProvider, ?> implementationFactory,
            ServiceLifetime lifetime) {
        ServiceDescriptor descriptor = new ServiceDescriptor(serviceType, implementationFactory, lifetime);
        collection.add(descriptor);
        return collection;
    }
}
