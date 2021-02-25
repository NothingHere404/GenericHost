package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.abstractions.IServiceScope;

public interface IServiceProviderEngineCallback {
    void OnCreate(ServiceCallSite callSite);

    <T> void OnResolve(Class<T> serviceType, IServiceScope scope);
}