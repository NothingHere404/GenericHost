package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.abstractions.ServiceDescriptor;

import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

class CallSiteFactory {
    private static final int DefaultSlot = 0;
    private final ServiceDescriptor[] _descriptors;
    private final ConcurrentMap<Class<?>, ServiceCallSite> _callSiteCache = new ConcurrentHashMap<>();
    private final Map<Class<?>, ServiceDescriptorCacheItem> _descriptorLookup = new HashMap<>();

    public CallSiteFactory(List<ServiceDescriptor> descriptors) {
        _descriptors = descriptors.toArray(new ServiceDescriptor[]{});
        Populate();
    }

    private void Populate() {
        for (ServiceDescriptor descriptor : _descriptors) {
            Class<?> serviceType = descriptor.getServiceType();
            if (descriptor.getImplementationInstance() == null && descriptor.getImplementationFactory() == null) {
                Class<?> implementationType = descriptor.getImplementationType();
                if (Modifier.isAbstract(implementationType.getModifiers()) || implementationType.isInterface()) {
                    throw new IllegalArgumentException("服务: " + descriptor.getServiceType() + " 的实现类型: " + descriptor.getImplementationType() + " 不能实例化");
                }
            }
            Class<?> cacheKey = descriptor.getServiceType();
            ServiceDescriptorCacheItem cacheItem = _descriptorLookup.get(cacheKey);
            if (cacheItem == null) {
                cacheItem = new ServiceDescriptorCacheItem();
            }
            _descriptorLookup.put(cacheKey, cacheItem.Add(descriptor));
        }
    }

    ServiceCallSite GetCallSite(Type serviceType, CallSiteChain callSiteChain) {
        if (serviceType instanceof Class<?> serviceClass) {
            ServiceCallSite site = _callSiteCache.get(serviceClass);
            if (site != null) return site;
            return CreateCallSite(serviceClass, null, callSiteChain);
        }else if (serviceType instanceof ParameterizedType parameterizedType){
            ListCallSite callSite= (ListCallSite) CreateCallSite(ArrayList.class, (Class<?>) parameterizedType.getRawType(),callSiteChain);
            for (ServiceCallSite serviceCallSite : callSite.getServiceCallSites()) {
                if (serviceCallSite instanceof ConstructorCallSite constructorCallSite){
                    if(constructorCallSite.getConstructor().getDeclaringClass()==parameterizedType.getActualTypeArguments()[0]){
                        return constructorCallSite;
                    }
                }
            }
            return null;
        }else{
            return null;
        }
    }

    ServiceCallSite GetCallSite(Class<?> serviceType, Class<?> itemType, CallSiteChain callSiteChain) {
        ServiceCallSite site = _callSiteCache.get(serviceType);
        if (site != null) return site;
        return CreateCallSite(serviceType, itemType, callSiteChain);
    }

    ServiceCallSite GetCallSite(ServiceDescriptor serviceDescriptor, CallSiteChain callSiteChain) {
        ServiceDescriptorCacheItem descriptor = _descriptorLookup.get(serviceDescriptor.getServiceType());
        if (descriptor != null) {
            return TryCreateExact(serviceDescriptor, serviceDescriptor.getServiceType(), callSiteChain, descriptor.GetSlot(serviceDescriptor));
        }

        return null;
    }

    private ServiceCallSite CreateCallSite(Class<?> serviceType, Class<?> itemType, CallSiteChain callSiteChain) {
        callSiteChain.CheckCircularDependency(serviceType);

        ServiceCallSite callSite = TryCreateExact(serviceType, callSiteChain);
//        if (callSite == null) {
//            callSite = TryCreateOpenGeneric(serviceType, callSiteChain);
//        }
        if (callSite == null && itemType != null) {
            callSite = TryCreateList(serviceType, itemType, callSiteChain);
        }
        if (callSite != null) {
            _callSiteCache.put(serviceType, callSite);
        }

        return callSite;
    }

    private ServiceCallSite TryCreateExact(Class<?> serviceType, CallSiteChain callSiteChain) {
        ServiceDescriptorCacheItem descriptor = _descriptorLookup.get(serviceType);
        if (descriptor != null) {
            return TryCreateExact(descriptor.getLast(), serviceType, callSiteChain, DefaultSlot);
        }

        return null;
    }

//    private ServiceCallSite TryCreateOpenGeneric(Class<?> serviceType, CallSiteChain callSiteChain) {
    // todo 实现泛型类创建
////        ServiceDescriptorCacheItem descriptor =null;
////        if (descriptor!=null){
////            return TryCreateOpenGeneric(descriptor.getLast(), serviceType, callSiteChain, DefaultSlot, true);
////        }
//        return null;
//    }

    private ServiceCallSite TryCreateList(Class<?> serviceType, Class<?> itemType, CallSiteChain callSiteChain) {
        try {
            callSiteChain.Add(serviceType);
            if (List.class.isAssignableFrom(serviceType)) {
                CallSiteResultCacheLocation cacheLocation = CallSiteResultCacheLocation.Root;

                List<ServiceCallSite> callSites = new ArrayList<>();

                ServiceDescriptorCacheItem descriptors = _descriptorLookup.get(itemType);
                if (descriptors != null) {
                    for (int i = 0; i < descriptors.getCount(); i++) {
                        ServiceDescriptor descriptor = descriptors.get(i);

                        int slot = descriptors.getCount() - i - 1;

                        ServiceCallSite callSite = TryCreateExact(descriptor, itemType, callSiteChain, slot);
                        if (callSite != null) {
                            cacheLocation = GetCommonCacheLocation(cacheLocation, callSite.Cache.getLocation());
                            callSites.add(callSite);
                        }
                    }
                } else {
                    int slot = 0;

                    for (int i = _descriptors.length - 1; i > 0; i--) {
                        ServiceDescriptor descriptor = _descriptors[i];
                        ServiceCallSite callSite = TryCreateExact(descriptor, itemType, callSiteChain, slot);
//                        if (callSite == null) {
//                            callSite = TryCreateOpenGeneric(descriptor, itemType, callSiteChain, slot, false);
//                        }

                        if (callSite != null) {
                            slot++;

                            cacheLocation = GetCommonCacheLocation(cacheLocation, callSite.Cache.getLocation());
                            callSites.add(callSite);
                        }
                    }

                    Collections.reverse(callSites);
                }

                ResultCache resultCache = ResultCache.None;
                if (cacheLocation == CallSiteResultCacheLocation.Scope || cacheLocation == CallSiteResultCacheLocation.Root) {
                    resultCache = new ResultCache(cacheLocation, new ServiceCacheKey(serviceType, DefaultSlot));
                }

                return new ListCallSite(resultCache, itemType, callSites.toArray(new ServiceCallSite[]{}));
            }
            return null;
        } finally {
            callSiteChain.Remove(serviceType);
        }
    }

    private CallSiteResultCacheLocation GetCommonCacheLocation(CallSiteResultCacheLocation locationA, CallSiteResultCacheLocation locationB) {
        return CallSiteResultCacheLocation.ValueOf(Math.max(locationA.ordinal(), locationB.ordinal()));
    }

    private ServiceCallSite TryCreateExact(ServiceDescriptor descriptor, Class<?> serviceType, CallSiteChain callSiteChain, int slot) {
        if (serviceType == descriptor.getServiceType()) {
            ServiceCallSite callSite;
            ResultCache lifetime = new ResultCache(descriptor.getLifetime(), serviceType, slot);
            if (descriptor.getImplementationInstance() != null) {
                callSite = new ConstantCallSite(descriptor.getServiceType(), descriptor.getImplementationInstance());
            } else if (descriptor.getImplementationFactory() != null) {
                callSite = new FactoryCallSite(lifetime, descriptor.getServiceType(), descriptor.getImplementationFactory());
            } else if (descriptor.getImplementationType() != null) {
                callSite = CreateConstructorCallSite(lifetime, descriptor.getServiceType(), descriptor.getImplementationType(), callSiteChain);
            } else {
                throw new IllegalStateException("InvalidServiceDescriptor");
            }

            return callSite;
        }
        return null;
    }

    private ServiceCallSite CreateConstructorCallSite(
            ResultCache lifetime,
            Class<?> serviceType,
            Class<?> implementationType,
            CallSiteChain callSiteChain
    ) {
        try {
            callSiteChain.Add(serviceType, implementationType);
            Constructor<?>[] constructors = implementationType.getDeclaredConstructors();

            ServiceCallSite[] parameterCallSites = null;
            if (constructors.length == 0) {
                throw new IllegalStateException(String.format("类型: {%s} 没有匹配的构造函数", implementationType));
            } else if (constructors.length == 1) {
                Constructor<?> constructor = constructors[0];
                Parameter[] parameters = constructor.getParameters();
                if (parameters.length == 0) {
                    return new ConstructorCallSite(lifetime, serviceType, constructor);
                }

                parameterCallSites = CreateArgumentCallSites(
                        implementationType,
                        callSiteChain,
                        parameters,
                        true
                );
                return new ConstructorCallSite(lifetime, serviceType, constructor, parameterCallSites);
            }

            Arrays.sort(constructors, (a, b) -> Integer.compare(b.getParameters().length, a.getParameters().length));
            Constructor<?> bestConstructor = null;
            HashSet<Class<?>> bestConstructorParameterTypes = null;
            for (int i = 0; i < constructors.length; i++) {
                Parameter[] parameters = constructors[i].getParameters();
                ServiceCallSite[] currentParameterCallSites = CreateArgumentCallSites(
                        implementationType,
                        callSiteChain,
                        parameters,
                        false);

                if (currentParameterCallSites != null) {
                    if (bestConstructor == null) {
                        bestConstructor = constructors[i];
                        parameterCallSites = currentParameterCallSites;
                    } else {
                        if (bestConstructorParameterTypes == null) {
                            bestConstructorParameterTypes = new HashSet<>();
                            for (Parameter parameter : bestConstructor.getParameters()) {
                                bestConstructorParameterTypes.add(parameter.getType());
                            }
                        }

                        for (Parameter parameter : parameters) {
                            if (!bestConstructorParameterTypes.contains(parameter.getType())) {
                                // todo 填写报错信息
                                throw new IllegalStateException(String.join(
                                        "\n",
                                        String.format("AmbiguousConstructorException: {%s}", implementationType),
                                        bestConstructor.toString(),
                                        constructors[i].toString()
                                ));
                            }
                        }
                    }
                }
            }

            if (bestConstructor == null) {
                throw new IllegalStateException(String.format("类型: {%s} 无法被实例化", implementationType));
            } else {
                return new ConstructorCallSite(lifetime, serviceType, bestConstructor, parameterCallSites);
            }

        } finally {
            callSiteChain.Remove(serviceType);
        }
    }

//    private ServiceCallSite TryCreateOpenGeneric(ServiceDescriptor descriptor, Class<?> serviceType, CallSiteChain callSiteChain, int slot, boolean throwOnConstraintViolation) {
//        return null;
//    }

    private ServiceCallSite[] CreateArgumentCallSites(
            Class<?> implementationType,
            CallSiteChain callSiteChain,
            Parameter[] parameters,
            boolean throwIfCallSiteNotFound
    ) {
        ServiceCallSite[] parameterCallSites = new ServiceCallSite[parameters.length];
        for (int index = 0; index < parameters.length; index++) {
            Type parameterType = parameters[index].getParameterizedType();
            ServiceCallSite callSite = GetCallSite(parameterType, callSiteChain);
            if (callSite == null) {
                if (throwIfCallSiteNotFound) {
                    throw new IllegalStateException(String.format(
                            "无法找到 {%s} 的参数 {%s} ",
                            implementationType,
                            parameterType
                    ));
                }
                return null;
            }
            parameterCallSites[index] = callSite;
        }

        return parameterCallSites;
    }

    public void Add(Class<?> type, ServiceCallSite serviceCallSite) {
        _callSiteCache.put(type, serviceCallSite);
    }

    private static class ServiceDescriptorCacheItem {
        private ServiceDescriptor _item;
        private List<ServiceDescriptor> _items;

        public ServiceDescriptor getLast() {
            if (_items != null && _items.size() > 0) {
                return _items.get(_items.size() - 1);
            }
            return _item;
        }

        public int getCount() {
            if (_item == null) {
                return 0;
            }
            if (_items != null) {
                return 1 + _items.size();
            }
            return 1;
        }

        public ServiceDescriptor get(int index) {
            if (index >= getCount()) {
                throw new ArrayIndexOutOfBoundsException(index);
            }

            if (index == 0) {
                return _item;
            }

            return _items.get(index - 1);
        }

        public int GetSlot(ServiceDescriptor descriptor) {
            if (descriptor == _item) {
                return 0;
            }

            if (_items != null) {
                int index = _items.indexOf(descriptor);
                if (index != -1) {
                    return index + 1;
                }
            }

            throw new IllegalStateException("ServiceDescriptorNotExist");
        }

        public ServiceDescriptorCacheItem Add(ServiceDescriptor descriptor) {
            ServiceDescriptorCacheItem newCacheItem = new ServiceDescriptorCacheItem();
            if (_item == null) {
                newCacheItem._item = descriptor;
            } else {
                newCacheItem._item = _item;
                if (_items == null) {
                    _items = new ArrayList<>();
                }
                newCacheItem._items = _items;
                newCacheItem._items.add(descriptor);
            }
            return newCacheItem;
        }
    }
}
