package io.gitee.nn.dependencyinjection.servicelookup;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class CallSiteRuntimeResolver extends CallSiteVisitor<CallSiteRuntimeResolver.RuntimeResolverContext, Object> {

    public Object Resolve(ServiceCallSite callSite, ServiceProviderEngineScope scope) {
        RuntimeResolverContext context = new RuntimeResolverContext();
        context.Scope = scope;
        return VisitCallSite(callSite, context);
    }

    @Override
    protected Object VisitDisposeCache(ServiceCallSite transientCallSite, RuntimeResolverContext context) {
        return context.Scope.CaptureDisposable(VisitCallSiteMain(transientCallSite, context));
    }

    @Override
    protected Object VisitConstructor(ConstructorCallSite constructorCallSite, RuntimeResolverContext context) {
        Object[] parameterValues;
        if (constructorCallSite.getParameterCallSites().length == 0) {
            parameterValues = new Object[]{};
        } else {
            parameterValues = new Object[constructorCallSite.getParameterCallSites().length];
            for (int index = 0; index < parameterValues.length; index++) {
                parameterValues[index] = VisitCallSite(constructorCallSite.getParameterCallSites()[index], context);
            }
        }

        try {
            return constructorCallSite.getConstructor().newInstance(parameterValues);
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected Object VisitRootCache(ServiceCallSite callSite, RuntimeResolverContext context) {
        RuntimeResolverLock lockType = RuntimeResolverLock.Root;

        // todo 实现锁

//        try {
        return ResolveService(callSite, context, lockType, context.Scope.getEngine().getRoot());
//        } finally {
//            // todo 实现解锁
//        }
    }

    @Override
    protected Object VisitScopeCache(ServiceCallSite callSite, RuntimeResolverContext context) {
        return context.Scope == context.Scope.getEngine().getRoot() ?
                VisitRootCache(callSite, context) :
                VisitCache(callSite, context, context.Scope, RuntimeResolverLock.Scope);
    }

    private Object VisitCache(ServiceCallSite callSite, RuntimeResolverContext context, ServiceProviderEngineScope serviceProviderEngine, RuntimeResolverLock lockType) {
        // todo 实现锁
//        Map<ServiceCacheKey, Object> resolvedServices = serviceProviderEngine.getResolvedServices();
//        if ((context.AcquiredLocks.getValue() & lockType.getValue()) == 0) {
//            // todo 实现锁
//        }

//        try {
        return ResolveService(callSite, context, lockType, serviceProviderEngine);
//        } finally {
//            // todo 实现锁
//        }
    }

    private Object ResolveService(ServiceCallSite callSite, RuntimeResolverContext context, RuntimeResolverLock lockType, ServiceProviderEngineScope serviceProviderEngine) {
        Map<ServiceCacheKey, Object> resolvedServices = serviceProviderEngine.getResolvedServices();

        Object resolved = resolvedServices.get(callSite.Cache.getKey());
        if (resolved != null) {
            return resolved;
        }

        RuntimeResolverContext newContext = new RuntimeResolverContext();
        newContext.Scope = serviceProviderEngine;
        newContext.AcquiredLocks = RuntimeResolverLock.ValueOf(context.AcquiredLocks.getValue() | lockType.getValue());
        resolved = VisitCallSiteMain(callSite, newContext);
        serviceProviderEngine.CaptureDisposable(resolved);
        resolvedServices.put(callSite.Cache.getKey(), resolved);
        return resolved;
    }

    @Override
    protected Object VisitConstant(ConstantCallSite constantCallSite, RuntimeResolverContext context) {
        return constantCallSite.getDefaultValue();
    }

    @Override
    protected Object VisitServiceProvider(ServiceProviderCallSite serviceProviderCallSite, RuntimeResolverContext context) {
        return context.Scope;
    }

    @Override
    protected Object VisitServiceScopeFactory(ServiceScopeFactoryCallSite serviceScopeFactoryCallSite, RuntimeResolverContext context) {
        return context.Scope.getEngine();
    }

    @Override
    protected Object VisitList(ListCallSite listCallSite, RuntimeResolverContext context) {
        List<Object> array = new ArrayList<>();
        for (int index = 0; index < listCallSite.getServiceCallSites().length; index++) {
            Object value = VisitCallSite(listCallSite.getServiceCallSites()[index], context);
            array.add(value);
        }
        return array;
    }

    @Override
    protected Object VisitFactory(FactoryCallSite factoryCallSite, RuntimeResolverContext context) {
        return factoryCallSite.getFactory().apply(context.Scope);
    }

    enum RuntimeResolverLock {
        None(0),
        Scope(1),
        Root(2);
        private final int value;

        RuntimeResolverLock(int value) {
            this.value = value;
        }

        public static RuntimeResolverLock ValueOf(int value) {
            switch (value) {
                case 0:
                    return None;
                case 1:
                    return Scope;
                case 2:
                    return Root;
                default:
                    throw new IndexOutOfBoundsException();
            }
        }

        public int getValue() {
            return value;
        }
    }

    static class RuntimeResolverContext {
        public ServiceProviderEngineScope Scope;

        public RuntimeResolverLock AcquiredLocks = RuntimeResolverLock.None;
    }

}
