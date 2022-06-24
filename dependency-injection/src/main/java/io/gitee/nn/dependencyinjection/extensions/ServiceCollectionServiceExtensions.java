package io.gitee.nn.dependencyinjection.extensions;

import io.gitee.nn.dependencyinjection.abstractions.IServiceCollection;
import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;
import io.gitee.nn.dependencyinjection.abstractions.ServiceDescriptor;
import io.gitee.nn.dependencyinjection.abstractions.ServiceLifetime;
import io.gitee.nn.system.ArgumentNullException;

import java.util.function.Function;

public class ServiceCollectionServiceExtensions {
    private final IServiceCollection services;

    public ServiceCollectionServiceExtensions(IServiceCollection services) {
        this.services = services;
    }

    public static ServiceCollectionServiceExtensions withServices(IServiceCollection services) {
        if (services == null) {
            throw new ArgumentNullException("services");
        }
        return new ServiceCollectionServiceExtensions(services);
    }

    public <TService, TImplementation extends TService> ServiceCollectionServiceExtensions AddTransient(
            Class<TService> serviceType,
            Class<TImplementation> implementationType
    ) {

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }

        if (implementationType == null) {
            throw new ArgumentNullException("implementationType");
        }

        return Add(serviceType, implementationType, ServiceLifetime.Transient);
    }

    public <TService> ServiceCollectionServiceExtensions AddTransient(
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

        return Add(serviceType, implementationFactory, ServiceLifetime.Transient);
    }

    public <TService> ServiceCollectionServiceExtensions AddTransient(
            Class<TService> serviceType
    ) {
        if (services == null) {
            throw new ArgumentNullException("services");
        }

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }

        return AddTransient(serviceType, serviceType);
    }

    public <TService, TImplementation extends TService> ServiceCollectionServiceExtensions AddScoped(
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

        return Add(serviceType, implementationType, ServiceLifetime.Scoped);
    }

    public <TService> ServiceCollectionServiceExtensions AddScoped(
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

        return Add(serviceType, implementationFactory, ServiceLifetime.Scoped);
    }

    public <TService> ServiceCollectionServiceExtensions AddScoped(
            Class<TService> serviceType
    ) {
        if (services == null) {
            throw new ArgumentNullException(("services"));
        }

        if (serviceType == null) {
            throw new ArgumentNullException(("serviceType"));
        }

        return AddScoped(serviceType, serviceType);
    }

    public <TService, TImplementation extends TService> ServiceCollectionServiceExtensions AddSingleton(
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

        return Add(serviceType, implementationType, ServiceLifetime.Singleton);
    }

    public <TService> ServiceCollectionServiceExtensions AddSingleton(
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

        return Add(serviceType, implementationFactory, ServiceLifetime.Singleton);
    }

    public <TService> ServiceCollectionServiceExtensions AddSingleton(
            Class<TService> implementationType
    ) {
        if (services == null) {
            throw new ArgumentNullException(("services"));
        }

        if (implementationType == null) {
            throw new ArgumentNullException(("implementationInstance"));
        }

        Class<?>[] interfaces = implementationType.getInterfaces();
        if (interfaces.length > 0) {
            for (Class<?> serviceType : interfaces) {
                AddSingleton((Class<? super TService>) serviceType, implementationType);
            }
        }
        return AddSingleton(implementationType, implementationType);
    }

    public <TService> ServiceCollectionServiceExtensions AddSingleton(
            TService implementationInstance
    ) {
        if (services == null) {
            throw new ArgumentNullException(("services"));
        }

        if (implementationInstance == null) {
            throw new ArgumentNullException(("implementationInstance"));
        }

        return AddSingleton((Class<TService>) implementationInstance.getClass(), implementationInstance);
    }

    public <TService> ServiceCollectionServiceExtensions AddSingleton(
            Class<TService> serviceType,
            TService implementationInstance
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
        return this;
    }

    private <TService, TImplementation extends TService> ServiceCollectionServiceExtensions Add(
            Class<TService> serviceType,
            Class<TImplementation> implementationType,
            ServiceLifetime lifetime) {
        ServiceDescriptor descriptor = new ServiceDescriptor(serviceType, implementationType, lifetime);
        services.add(descriptor);
        return this;
    }

    private <TService> ServiceCollectionServiceExtensions Add(
            Class<TService> serviceType,
            Function<IServiceProvider, ?> implementationFactory,
            ServiceLifetime lifetime) {
        ServiceDescriptor descriptor = new ServiceDescriptor(serviceType, implementationFactory, lifetime);
        services.add(descriptor);
        return this;
    }

    public IServiceCollection toServiceCollection() {
        return services;
    }
}
