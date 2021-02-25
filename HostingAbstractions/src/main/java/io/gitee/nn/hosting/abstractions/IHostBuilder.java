package io.gitee.nn.hosting.abstractions;

import io.gitee.nn.configuration.abstractions.IConfigurationBuilder;
import io.gitee.nn.dependencyinjection.abstractions.IServiceCollection;
import io.gitee.nn.dependencyinjection.abstractions.IServiceProviderFactory;

import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

public interface IHostBuilder {
    Map<Object, Object> getProperties();

    IHostBuilder ConfigureHostConfiguration(Consumer<IConfigurationBuilder> configureDelegate);

    IHostBuilder ConfigureAppConfiguration(BiConsumer<HostBuilderContext, IConfigurationBuilder> configureDelegate);

    IHostBuilder ConfigureServices(BiConsumer<HostBuilderContext, IServiceCollection> configureDelegate);

    <TContainerBuilder> IHostBuilder UseServiceProviderFactory(IServiceProviderFactory<TContainerBuilder> factory);

    <TContainerBuilder> IHostBuilder UseServiceProviderFactory(Function<HostBuilderContext, IServiceProviderFactory<TContainerBuilder>> factory);

    <TContainerBuilder> IHostBuilder ConfigureContainer(BiConsumer<HostBuilderContext, TContainerBuilder> configureDelegate);

    IHost Build();
}
