package io.gitee.nn.dependencyinjection.servicelookup;

public abstract class ServiceCallSite {
    public final ResultCache Cache;

    protected ServiceCallSite(ResultCache cache) {
        Cache = cache;
    }

    public abstract Class<?> getServiceType();

    public abstract Class<?> getImplementationType();

    public abstract CallSiteKind getKind();

    public boolean getCaptureDisposable() {
        return getImplementationType() == null ||
                AutoCloseable.class.isAssignableFrom(getImplementationType());
    }
}
