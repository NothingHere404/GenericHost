package io.gitee.nn.hosting;

import io.gitee.nn.dependencyinjection.abstractions.IServiceCollection;
import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;

interface IServiceFactoryAdapter {
    Object CreateBuilder(IServiceCollection services);

    IServiceProvider CreateServiceProvider(Object containerBuilder);
}
