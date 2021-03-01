package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;

import java.util.function.Function;

class FactoryCallSite extends ServiceCallSite {
    private final Function<IServiceProvider, ?> _factory;
    private final Class<?> _serviceType;

    public FactoryCallSite(ResultCache cache, Class<?> serviceType, Function<IServiceProvider, ?> factory) {
        super(cache);
        _factory = factory;
        _serviceType = serviceType;
    }

    public Function<IServiceProvider, ?> getFactory() {
        return _factory;
    }

    @Override
    public Class<?> getServiceType() {
        return _serviceType;
    }

    @Override
    public Class<?> getImplementationType() {
        return null;
    }

    @Override
    public CallSiteKind getKind() {
        return CallSiteKind.Factory;
    }
}
