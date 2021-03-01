package io.gitee.nn.dependencyinjection.servicelookup;

import java.lang.reflect.Constructor;

class ConstructorCallSite extends ServiceCallSite {
    private final ServiceCallSite[] _parameterCallSites;
    private final Class<?> _serviceType;
    private final Constructor<?> _constructor;

    public ConstructorCallSite(ResultCache cache, Class<?> serviceType, Constructor<?> constructor) {
        this(cache, serviceType, constructor, new ServiceCallSite[]{});
    }

    public ConstructorCallSite(ResultCache cache, Class<?> serviceType, Constructor<?> constructor, ServiceCallSite[] parameterCallSites) {
        super(cache);
        if (!serviceType.isAssignableFrom(constructor.getDeclaringClass())) {
            throw new IllegalArgumentException("实现类: " + constructor.getDeclaringClass() + ",无法转换为: " + serviceType);
        }
        _serviceType = serviceType;
        _constructor = constructor;
        _parameterCallSites = parameterCallSites;
    }

    Constructor<?> getConstructor() {
        return _constructor;
    }

    ServiceCallSite[] getParameterCallSites() {
        return _parameterCallSites;
    }

    @Override
    public Class<?> getServiceType() {
        return _serviceType;
    }

    @Override
    public Class<?> getImplementationType() {
        return _constructor.getDeclaringClass();
    }

    @Override
    public CallSiteKind getKind() {
        return CallSiteKind.Constructor;
    }
}
