package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.abstractions.ServiceDescriptor;

import java.util.List;
import java.util.function.Function;

class RuntimeServiceProviderEngine extends ServiceProviderEngine {
    public RuntimeServiceProviderEngine(List<ServiceDescriptor> serviceDescriptors) {
        super(serviceDescriptors);
    }

    @Override
    protected Function<ServiceProviderEngineScope, Object> RealizeService(ServiceCallSite callSite) {
        return scope ->
        {
            Function<ServiceProviderEngineScope, Object> realizedService = p -> RuntimeResolver.Resolve(callSite, p);

            RealizedServices.put(callSite.getServiceType(), realizedService);
            return realizedService.apply(scope);
        };
    }
}
