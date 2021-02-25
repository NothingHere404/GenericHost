package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.abstractions.IServiceScopeFactory;

class ServiceScopeFactoryCallSite extends ServiceCallSite {
    public ServiceScopeFactoryCallSite() {
        super(ResultCache.None);
    }

    @Override
    public Class<?> getServiceType() {
        return IServiceScopeFactory.class;
    }

    @Override
    public Class<?> getImplementationType() {
        return ServiceProviderEngine.class;
    }

    @Override
    public CallSiteKind getKind() {
        return CallSiteKind.ServiceScopeFactory;
    }
}
