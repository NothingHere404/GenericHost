package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;
import io.gitee.nn.dependencyinjection.abstractions.IServiceScope;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;

class ServiceProviderEngineScope implements IServiceScope, IServiceProvider {
    private final Lock _disposeLock = new ReentrantLock();
    private final Map<ServiceCacheKey, Object> ResolvedServices;
    private final ServiceProviderEngine Engine;
    Consumer<Object> _captureDisposableCallback;
    private List<Object> _disposables = null;
    private boolean _disposed;

    public ServiceProviderEngineScope(ServiceProviderEngine engine) {
        this(engine, false);
    }

    public ServiceProviderEngineScope(ServiceProviderEngine engine, boolean isRoot) {
        Engine = engine;
        ResolvedServices = isRoot ? new ConcurrentHashMap<>() : new HashMap<>();
    }

    Map<ServiceCacheKey, Object> getResolvedServices() {
        return ResolvedServices;
    }

    public ServiceProviderEngine getEngine() {
        return Engine;
    }

    @Override
    public <T> T GetService(Class<T> serviceType) {
        if (_disposed) {
            ThrowHelper.ThrowObjectDisposedException();
        }

        return Engine.GetService(serviceType, this);
    }

    @Override
    public <T> List<T> GetService(Class<? extends List> serviceType, Class<T> itemType) {
        if (_disposed) {
            ThrowHelper.ThrowObjectDisposedException();
        }

        return Engine.GetService(serviceType, itemType, this);
    }

    @Override
    public IServiceProvider GetServiceProvider() {
        return this;
    }

    Object CaptureDisposable(Object service) {
        if (_captureDisposableCallback != null) {
            _captureDisposableCallback.accept(service);
        }

        if (Objects.equals(this, service) || !(service instanceof AutoCloseable)) {
            return service;
        }

        _disposeLock.lock();
        if (_disposed) {
            AutoCloseable closeable = (AutoCloseable) service;
            try {
                closeable.close();
            } catch (Exception e) {
                ThrowHelper.ThrowObjectDisposedException();
            }
        }

        if (_disposables == null) {
            _disposables = new ArrayList<>();
        }

        _disposables.add(service);
        _disposeLock.unlock();
        return service;
    }

    @Override
    public void close() throws Exception {
        List<Object> toDispose = BeginDispose();
        if (toDispose != null) {
            for (int i = toDispose.size() - 1; i >= 0; i--) {
                if (toDispose.get(i) instanceof AutoCloseable) {
                    ((AutoCloseable) toDispose.get(i)).close();
                }
            }
        }
    }

    private List<Object> BeginDispose() {
        List<Object> toDispose;
        _disposeLock.lock();
        if (_disposed) {
            _disposeLock.unlock();
            return null;
        }
        _disposed = true;
        toDispose = _disposables;
        _disposables = null;
        _disposeLock.unlock();
        return toDispose;
    }
}
