package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;
import io.gitee.nn.dependencyinjection.abstractions.IServiceScope;
import io.gitee.nn.dependencyinjection.abstractions.ServiceDescriptor;

public interface IServiceProviderEngine extends IServiceProvider, AutoCloseable {
    IServiceScope getRootScope();

    void InitializeCallback(IServiceProviderEngineCallback callback);

    void ValidateService(ServiceDescriptor descriptor);
}
