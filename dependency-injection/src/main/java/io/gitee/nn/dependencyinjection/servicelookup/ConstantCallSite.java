package io.gitee.nn.dependencyinjection.servicelookup;


import io.gitee.nn.system.ArgumentNullException;

class ConstantCallSite extends ServiceCallSite {
    private final Class<?> _serviceType;
    private final Object DefaultValue;

    public ConstantCallSite(Class<?> serviceType, Object defaultValue) {
        super(ResultCache.None);

        if (serviceType == null) {
            throw new ArgumentNullException("serviceType");
        }
        _serviceType = serviceType;
        if (defaultValue != null && !serviceType.isInstance(defaultValue)) {
            throw new IllegalArgumentException();
        }

        DefaultValue = defaultValue;
    }

    Object getDefaultValue() {
        return DefaultValue;
    }

    @Override
    public Class<?> getServiceType() {
        if (DefaultValue != null) {
            return DefaultValue.getClass();
        }
        return _serviceType;
    }

    @Override
    public Class<?> getImplementationType() {
        if (DefaultValue != null) {
            return DefaultValue.getClass();
        }
        return _serviceType;
    }

    @Override
    public CallSiteKind getKind() {
        return CallSiteKind.Constant;
    }
}
