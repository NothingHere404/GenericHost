package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;
import io.gitee.nn.dependencyinjection.abstractions.IServiceScope;
import io.gitee.nn.dependencyinjection.abstractions.IServiceScopeFactory;
import io.gitee.nn.dependencyinjection.abstractions.ServiceDescriptor;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiFunction;
import java.util.function.Function;

abstract class ServiceProviderEngine implements IServiceProviderEngine, IServiceScopeFactory {
    private final BiFunction<Class<?>, Class<?>, Function<ServiceProviderEngineScope, Object>> _createServiceAccessor;
    private final ServiceProviderEngineScope Root;
    protected CallSiteRuntimeResolver RuntimeResolver;
    ConcurrentMap<Class<?>, Function<ServiceProviderEngineScope, Object>> RealizedServices;
    CallSiteFactory _callSiteFactory;
    private IServiceProviderEngineCallback _callback;
    private boolean _disposed;

    protected ServiceProviderEngine(List<ServiceDescriptor> serviceDescriptors) {
        _createServiceAccessor = this::CreateServiceAccessor;
        Root = new ServiceProviderEngineScope(this, true);
        RuntimeResolver = new CallSiteRuntimeResolver();
        _callSiteFactory = new CallSiteFactory(serviceDescriptors);
        _callSiteFactory.Add(IServiceProvider.class, new ServiceProviderCallSite());
        _callSiteFactory.Add(IServiceScopeFactory.class, new ServiceScopeFactoryCallSite());
        RealizedServices = new ConcurrentHashMap<>();
    }

    public ConcurrentMap<Class<?>, Function<ServiceProviderEngineScope, Object>> getRealizedServices() {
        return RealizedServices;
    }

    public CallSiteFactory getCallSiteFactory() {
        return _callSiteFactory;
    }

    public CallSiteRuntimeResolver getRuntimeResolver() {
        return RuntimeResolver;
    }

    public ServiceProviderEngineScope getRoot() {
        return Root;
    }

    public IServiceScope getRootScope() {
        return Root;
    }

    @Override
    public void InitializeCallback(IServiceProviderEngineCallback callback) {
        _callback = callback;
    }

    public void ValidateService(ServiceDescriptor descriptor) {
        try {
            ServiceCallSite callSite = _callSiteFactory.GetCallSite(descriptor, new CallSiteChain());
            if (callSite != null) {
                if (_callback != null)
                    _callback.OnCreate(callSite);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error while validating the service descriptor '" + descriptor + "': " + e.getMessage() + "", e);
        }
    }

    @Override
    public <T> T GetService(Class<T> serviceType) {
        return GetService(serviceType, Root);
    }

    @Override
    public <T> List<T> GetService(Class<? extends List> serviceType, Class<T> itemType) {
        return GetService(serviceType, itemType, Root);
    }

    protected abstract Function<ServiceProviderEngineScope, Object> RealizeService(ServiceCallSite callSite);

    @Override
    public void close() {
        _disposed = true;
        try {
            Root.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    <T> T GetService(Class<T> serviceType, ServiceProviderEngineScope serviceProviderEngineScope) {
        if (_disposed) {
            ThrowHelper.ThrowObjectDisposedException();
        }

        Function<ServiceProviderEngineScope, Object> realizedService = RealizedServices.get(serviceType);
        if (realizedService == null) {
            realizedService = _createServiceAccessor.apply(serviceType, null);
            RealizedServices.put(serviceType, realizedService);
        }
        if (_callback != null) {
            _callback.OnResolve(serviceType, serviceProviderEngineScope);
        }
        if (realizedService != null) {
            return (T) realizedService.apply(serviceProviderEngineScope);
        }
        return null;
    }

    <T> List<T> GetService(Class<? extends List> serviceType, Class<T> itemType, ServiceProviderEngineScope serviceProviderEngineScope) {
        if (_disposed) {
            ThrowHelper.ThrowObjectDisposedException();
        }

        Function<ServiceProviderEngineScope, Object> realizedService = RealizedServices.get(serviceType);
        if (realizedService == null) {
            realizedService = _createServiceAccessor.apply(serviceType, itemType);
            RealizedServices.put(serviceType, realizedService);
        }
        if (_callback != null) {
            _callback.OnResolve(serviceType, serviceProviderEngineScope);
        }
        if (realizedService != null) {
            return (List<T>) realizedService.apply(serviceProviderEngineScope);
        }
        return null;
    }

    public IServiceScope CreateScope() {
        if (_disposed) {
            ThrowHelper.ThrowObjectDisposedException();
        }
        return new ServiceProviderEngineScope(this);
    }

    @NotNull
    private Function<ServiceProviderEngineScope, Object> CreateServiceAccessor(@NotNull Class<?> serviceType, Class<?> itemType) {
        ServiceCallSite callSite;
        if (itemType == null) {
            callSite = _callSiteFactory.GetCallSite(serviceType, new CallSiteChain());
        }else{
            callSite = _callSiteFactory.GetCallSite(serviceType,itemType,new CallSiteChain());
        }
        if (callSite != null) {
//            DependencyInjectionEventSource.Log.CallSiteBuilt(serviceType, callSite);
            if (_callback != null) {
                _callback.OnCreate(callSite);
            }
            return RealizeService(callSite);
        }

        return obj -> null;
    }
}
