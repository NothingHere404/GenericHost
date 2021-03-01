package io.gitee.nn.dependencyinjection.servicelookup;


abstract class CallSiteVisitor<TArgument, TResult> {
    protected TResult VisitCallSite(ServiceCallSite callSite, TArgument argument) {
        switch (callSite.Cache.getLocation()) {
            case Root:
                return VisitRootCache(callSite, argument);
            case Scope:
                return VisitScopeCache(callSite, argument);
            case Dispose:
                return VisitDisposeCache(callSite, argument);
            case None:
                return VisitNoCache(callSite, argument);
            default:
                throw new IllegalArgumentException();
        }
    }

    protected TResult VisitCallSiteMain(ServiceCallSite callSite, TArgument argument) {
        switch (callSite.getKind()) {
            case Factory:
                return VisitFactory((FactoryCallSite) callSite, argument);
            case List:
                return VisitList((ListCallSite) callSite, argument);
            case Constructor:
                return VisitConstructor((ConstructorCallSite) callSite, argument);
            case Constant:
                return VisitConstant((ConstantCallSite) callSite, argument);
            case ServiceProvider:
                return VisitServiceProvider((ServiceProviderCallSite) callSite, argument);
            case ServiceScopeFactory:
                return VisitServiceScopeFactory((ServiceScopeFactoryCallSite) callSite, argument);
            default:
                throw new RuntimeException(callSite.getClass() + " 不被支持");
        }
    }

    protected TResult VisitNoCache(ServiceCallSite callSite, TArgument argument) {
        return VisitCallSiteMain(callSite, argument);
    }

    protected TResult VisitDisposeCache(ServiceCallSite callSite, TArgument argument) {
        return VisitCallSiteMain(callSite, argument);
    }

    protected TResult VisitRootCache(ServiceCallSite callSite, TArgument argument) {
        return VisitCallSiteMain(callSite, argument);
    }

    protected TResult VisitScopeCache(ServiceCallSite callSite, TArgument argument) {
        return VisitCallSiteMain(callSite, argument);
    }

    protected abstract TResult VisitConstructor(ConstructorCallSite constructorCallSite, TArgument argument);

    protected abstract TResult VisitConstant(ConstantCallSite constantCallSite, TArgument argument);

    protected abstract TResult VisitServiceProvider(ServiceProviderCallSite serviceProviderCallSite, TArgument argument);

    protected abstract TResult VisitServiceScopeFactory(ServiceScopeFactoryCallSite serviceScopeFactoryCallSite, TArgument argument);

    protected abstract TResult VisitList(ListCallSite listCallSite, TArgument argument);

    protected abstract TResult VisitFactory(FactoryCallSite factoryCallSite, TArgument argument);
}
