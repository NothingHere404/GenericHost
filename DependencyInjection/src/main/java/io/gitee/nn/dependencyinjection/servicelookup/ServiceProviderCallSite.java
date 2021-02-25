package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.ServiceProvider;
import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;

class ServiceProviderCallSite extends ServiceCallSite {
    public ServiceProviderCallSite() {
        super(ResultCache.None);
    }

    @Override
    public Class<?> getServiceType() {
        return IServiceProvider.class;
    }

    @Override
    public Class<?> getImplementationType() {
        return ServiceProvider.class;
    }

    @Override
    public CallSiteKind getKind() {
        return CallSiteKind.ServiceProvider;
    }
}
