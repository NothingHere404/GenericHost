package io.gitee.nn.dependencyinjection.abstractions;

public interface IServiceProviderFactory<TContainerBuilder> {
    TContainerBuilder CreateBuilder(IServiceCollection services);

    IServiceProvider CreateServiceProvider(TContainerBuilder containerBuilder);
}
