package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.abstractions.ServiceLifetime;

class ResultCache {
    public static final ResultCache None = new ResultCache(CallSiteResultCacheLocation.None, ServiceCacheKey.Empty);
    private CallSiteResultCacheLocation Location;
    private ServiceCacheKey Key;

    ResultCache(CallSiteResultCacheLocation lifetime, ServiceCacheKey cacheKey) {
        Location = lifetime;
        Key = cacheKey;
    }

    public ResultCache(ServiceLifetime lifetime, Class<?> type, int slot) {
        switch (lifetime) {
            case Singleton -> Location = CallSiteResultCacheLocation.Root;
            case Scoped -> Location = CallSiteResultCacheLocation.Scope;
            case Transient -> Location = CallSiteResultCacheLocation.Dispose;
            default -> Location = CallSiteResultCacheLocation.None;
        }
        Key = new ServiceCacheKey(type, slot);
    }

    public CallSiteResultCacheLocation getLocation() {
        return Location;
    }

    public void setLocation(CallSiteResultCacheLocation location) {
        Location = location;
    }

    public ServiceCacheKey getKey() {
        return Key;
    }

    public void setKey(ServiceCacheKey key) {
        Key = key;
    }
}
