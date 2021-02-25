package io.gitee.nn.dependencyinjection.abstractions;

import java.lang.reflect.TypeVariable;
import java.util.function.Function;

public class ServiceDescriptor {
    private final ServiceLifetime Lifetime;
    private final Class<?> ServiceType;
    private Object ImplementationInstance;
    private Class<?> ImplementationType;
    private Function<IServiceProvider, ?> ImplementationFactory;

    public ServiceDescriptor(
            Class<?> serviceType,
            Class<?> implementationType,
            ServiceLifetime lifetime
    ) {
        this(serviceType, lifetime);
        if (serviceType == null) {
            throw new IllegalArgumentException("serviceType 不能为空");
        }

        if (implementationType == null) {
            throw new IllegalArgumentException("implementationType 不能为空");
        }
        ImplementationType = implementationType;
    }

    public ServiceDescriptor(
            Class<?> serviceType,
            Object instance
    ) {
        this(serviceType, ServiceLifetime.Singleton);
        if (serviceType == null) {
            throw new IllegalArgumentException("serviceType 不能为空");
        }

        if (instance == null) {
            throw new IllegalArgumentException("instance 不能为空");
        }

        ImplementationInstance = instance;
    }

    public ServiceDescriptor(
            Class<?> serviceType,
            Function<IServiceProvider, ?> factory,
            ServiceLifetime lifetime
    ) {
        this(serviceType, lifetime);
        if (serviceType == null) {
            throw new IllegalArgumentException("serviceType 不能为空");
        }

        if (factory == null) {
            throw new IllegalArgumentException("factory 不能为空");
        }

        ImplementationFactory = factory;
    }

    private ServiceDescriptor(Class<?> serviceType, ServiceLifetime lifetime) {
        Lifetime = lifetime;
        ServiceType = serviceType;
    }

    public static <TService, TImplementation extends TService> ServiceDescriptor Transient(Class<TService> service, Class<TImplementation> implementationType) {
        if (service == null) {
            throw new IllegalArgumentException("service 不能为空");
        }

        if (implementationType == null) {
            throw new IllegalArgumentException("implementationType 不能为空");
        }
        return Describe(service, implementationType, ServiceLifetime.Transient);
    }

    public static <TService, TImplementation extends TService> ServiceDescriptor Transient(Class<TService> service, Class<TImplementation> implementationType, Function<IServiceProvider, TImplementation> implementationFactory) {
        return Describe(service, implementationType, ServiceLifetime.Transient);
    }

    public static <TService> ServiceDescriptor Transient(Class<TService> service, Function<IServiceProvider, TService> implementationFactory) {
        if (service == null) {
            throw new IllegalArgumentException("service 不能为空");
        }
        if (implementationFactory == null) {
            throw new IllegalArgumentException("implementationFactory 不能为空");
        }

        return Describe(service, implementationFactory, ServiceLifetime.Transient);
    }

    public static <TService, TImplementation extends TService> ServiceDescriptor Scoped(Class<TService> service, Class<TImplementation> implementationType) {
        if (service == null) {
            throw new IllegalArgumentException("service 不能为空");
        }

        if (implementationType == null) {
            throw new IllegalArgumentException("implementationType 不能为空");
        }
        return Describe(service, implementationType, ServiceLifetime.Scoped);
    }

    public static <TService, TImplementation extends TService> ServiceDescriptor Scoped(Class<TService> service, Class<TImplementation> implementationType, Function<IServiceProvider, TImplementation> implementationFactory) {
        return Describe(service, implementationType, ServiceLifetime.Scoped);
    }

    public static <TService> ServiceDescriptor Scoped(Class<TService> service, Function<IServiceProvider, TService> implementationFactory) {
        if (service == null) {
            throw new IllegalArgumentException("service 不能为空");
        }
        if (implementationFactory == null) {
            throw new IllegalArgumentException("implementationFactory 不能为空");
        }

        return Describe(service, implementationFactory, ServiceLifetime.Scoped);
    }

    public static <TService, TImplementation extends TService> ServiceDescriptor Singleton(Class<TService> service, Class<TImplementation> implementationType) {
        if (service == null) {
            throw new IllegalArgumentException("service 不能为空");
        }

        if (implementationType == null) {
            throw new IllegalArgumentException("implementationType 不能为空");
        }
        return Describe(service, implementationType, ServiceLifetime.Singleton);
    }

    public static <TService, TImplementation extends TService> ServiceDescriptor Singleton(Class<TService> service, Class<TImplementation> implementationType, Function<IServiceProvider, TImplementation> implementationFactory) {
        return Describe(service, implementationType, ServiceLifetime.Singleton);
    }

    public static <TService> ServiceDescriptor Singleton(Class<TService> service, Function<IServiceProvider, TService> implementationFactory) {
        if (service == null) {
            throw new IllegalArgumentException("service 不能为空");
        }
        if (implementationFactory == null) {
            throw new IllegalArgumentException("implementationFactory 不能为空");
        }

        return Describe(service, implementationFactory, ServiceLifetime.Singleton);
    }

    public static ServiceDescriptor Singleton(
            Class<?> serviceType,
            Object implementationInstance) {
        if (serviceType == null) {
            throw new IllegalArgumentException("serviceType 不能为空");
        }

        if (implementationInstance == null) {
            throw new IllegalArgumentException("implementationInstance 不能为空");
        }

        return new ServiceDescriptor(serviceType, implementationInstance);
    }

    public static <TService, TImplementation extends TService> ServiceDescriptor Describe(Class<TService> serviceType, Class<TImplementation> implementationType, ServiceLifetime lifetime) {
        return new ServiceDescriptor(serviceType, implementationType, lifetime);
    }

    public static ServiceDescriptor Describe(Class<?> serviceType, Function<IServiceProvider, ?> implementationFactory, ServiceLifetime lifetime) {
        return new ServiceDescriptor(serviceType, implementationFactory, lifetime);
    }

    public ServiceLifetime getLifetime() {
        return Lifetime;
    }

    public Class<?> getServiceType() {
        return ServiceType;
    }

    public Class<?> getImplementationType() {
        return ImplementationType;
    }

    public Object getImplementationInstance() {
        return ImplementationInstance;
    }

    public Function<IServiceProvider, ?> getImplementationFactory() {
        return ImplementationFactory;
    }

    @Override
    public String toString() {
        String lifetime = "ServiceType: " + ServiceType + " Lifetime: " + Lifetime;
        if (ImplementationType != null) {
            return lifetime + "ImplementationType: " + ImplementationType;
        }

        if (ImplementationFactory != null) {
            return lifetime + "ImplementationFactory: " + ImplementationFactory;
        }

        return lifetime + "ImplementationInstance: " + ImplementationInstance;
    }

    Class<?> GetImplementationType() {
        if (ImplementationType != null) {
            return ImplementationType;
        } else if (ImplementationInstance != null) {
            return ImplementationInstance.getClass();
        } else if (ImplementationFactory != null) {
            TypeVariable<? extends Class<?>>[] typeArguments = ImplementationFactory.getClass().getTypeParameters();

            return typeArguments[1].getClass();
        }

        return null;
    }
}
