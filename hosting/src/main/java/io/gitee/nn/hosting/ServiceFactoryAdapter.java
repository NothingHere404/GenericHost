package io.gitee.nn.hosting;

import io.gitee.nn.dependencyinjection.abstractions.IServiceCollection;
import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;
import io.gitee.nn.dependencyinjection.abstractions.IServiceProviderFactory;
import io.gitee.nn.hosting.abstractions.HostBuilderContext;
import io.gitee.nn.system.ArgumentNullException;

import java.util.function.Function;
import java.util.function.Supplier;

class ServiceFactoryAdapter<TContainerBuilder> implements IServiceFactoryAdapter {
    private IServiceProviderFactory<TContainerBuilder> serviceProviderFactory;
    private Supplier<HostBuilderContext> contextResolver;
    private Function<HostBuilderContext, IServiceProviderFactory<TContainerBuilder>> factoryResolver;

    public ServiceFactoryAdapter(IServiceProviderFactory<TContainerBuilder> serviceProviderFactory) {
        if (serviceProviderFactory == null)
            throw new ArgumentNullException("serviceProviderFactory");
        this.serviceProviderFactory = serviceProviderFactory;
    }

    public ServiceFactoryAdapter(Supplier<HostBuilderContext> contextResolver, Function<HostBuilderContext, IServiceProviderFactory<TContainerBuilder>> factoryResolver) {
        if (contextResolver == null)
            throw new ArgumentNullException("contextResolver");
        this.contextResolver = contextResolver;
        if (factoryResolver == null)
            throw new ArgumentNullException("factoryResolver");
        this.factoryResolver = factoryResolver;
    }

    @Override
    public TContainerBuilder CreateBuilder(IServiceCollection services) {
        if (serviceProviderFactory == null) {
            serviceProviderFactory = factoryResolver.apply(contextResolver.get());
            if (serviceProviderFactory == null) {
                throw new IllegalStateException("ResolverReturnedNull");
            }

        }
        return serviceProviderFactory.CreateBuilder(services);
    }

    @Override
    public IServiceProvider CreateServiceProvider(Object containerBuilder) {
        if (serviceProviderFactory == null) {
            throw new IllegalStateException("CreateBuilderCallBeforeCreateServiceProvider");
        }
        return serviceProviderFactory.CreateServiceProvider((TContainerBuilder) containerBuilder);
    }
}
