package io.gitee.nn.dependencyinjection;

import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;
import io.gitee.nn.dependencyinjection.abstractions.IServiceScope;
import io.gitee.nn.dependencyinjection.abstractions.ServiceDescriptor;
import io.gitee.nn.dependencyinjection.servicelookup.CallSiteValidator;
import io.gitee.nn.dependencyinjection.servicelookup.IServiceProviderEngine;
import io.gitee.nn.dependencyinjection.servicelookup.IServiceProviderEngineCallback;
import io.gitee.nn.dependencyinjection.servicelookup.ServiceCallSite;

import java.util.ArrayList;
import java.util.List;

public final class ServiceProvider implements IServiceProvider, AutoCloseable, IServiceProviderEngineCallback {
    private final IServiceProviderEngine _engine;
    private CallSiteValidator _callSiteValidator;

    public ServiceProvider(List<ServiceDescriptor> serviceDescriptors, IServiceProviderEngine engine, ServiceProviderOptions options) {
        _engine = engine;
        if (options.isValidateScopes()) {
            _engine.InitializeCallback(this);
            _callSiteValidator = new CallSiteValidator();
        }

        if (options.isValidateOnBuild()) {
            List<Exception> exceptions = null;
            for (ServiceDescriptor serviceDescriptor : serviceDescriptors) {
                try {
                    _engine.ValidateService(serviceDescriptor);
                } catch (Exception e) {
                    if (exceptions == null) {
                        exceptions = new ArrayList<>();
                    }
                    exceptions.add(e);
                }
            }

            if (exceptions != null) {
                throw new RuntimeException("Some services are not able to be constructed", exceptions.get(0));
            }
        }
    }

    @Override
    public <T> T GetService(Class<T> serviceType) {
        return _engine.GetService(serviceType);
    }

    @Override
    public <T> List<T> GetService(Class<? extends List> serviceType, Class<T> itemType) {
        return _engine.GetService(serviceType, itemType);
    }

    @Override
    public void close() throws Exception {
        _engine.close();
    }

    @Override
    public void OnCreate(ServiceCallSite callSite) {
        if (_callSiteValidator != null) {
            _callSiteValidator.ValidateCallSite(callSite);
        }
    }

    @Override
    public <T> void OnResolve(Class<T> serviceType, IServiceScope scope) {
        if (_callSiteValidator != null) {
            _callSiteValidator.ValidateResolution(serviceType, scope, _engine.getRootScope());
        }
    }
}
