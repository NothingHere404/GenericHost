package io.gitee.nn.dependencyinjection.servicelookup;

enum CallSiteKind {
    Factory,

    Constructor,

    Constant,

    List,

    ServiceProvider,

    Scope,

    Transient,

    CreateInstance,

    ServiceScopeFactory,

    Singleton
}
