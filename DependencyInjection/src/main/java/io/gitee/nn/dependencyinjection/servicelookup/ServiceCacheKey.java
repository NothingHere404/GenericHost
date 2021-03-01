package io.gitee.nn.dependencyinjection.servicelookup;

import java.util.Objects;

class ServiceCacheKey {
    public static final ServiceCacheKey Empty = new ServiceCacheKey(null, 0);

    private final Class<?> Type;
    private final int Slot;

    public ServiceCacheKey(Class<?> type, int slot) {
        Type = type;
        Slot = slot;
    }

    public Class<?> getType() {
        return Type;
    }

    public int getSlot() {
        return Slot;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ServiceCacheKey that = (ServiceCacheKey) o;
        return Slot == that.Slot && Objects.equals(Type, that.Type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Type, Slot);
    }
}
