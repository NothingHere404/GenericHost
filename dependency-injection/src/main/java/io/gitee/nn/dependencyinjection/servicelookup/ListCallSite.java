package io.gitee.nn.dependencyinjection.servicelookup;

import java.util.ArrayList;
import java.util.List;

public class ListCallSite extends ServiceCallSite {
    private final Class<?> _itemType;
    private final ServiceCallSite[] _serviceCallSites;

    public ListCallSite(ResultCache cache, Class<?> itemType, ServiceCallSite[] serviceCallSites) {
        super(cache);
        _itemType = itemType;
        _serviceCallSites = serviceCallSites;
    }

    Class<?> getItemType() {
        return _itemType;
    }

    ServiceCallSite[] getServiceCallSites() {
        return _serviceCallSites;
    }

    @Override
    public Class<?> getServiceType() {
        return List.class;
    }

    @Override
    public Class<?> getImplementationType() {
        return ArrayList.class;
    }

    @Override
    public CallSiteKind getKind() {
        return CallSiteKind.List;
    }
}
