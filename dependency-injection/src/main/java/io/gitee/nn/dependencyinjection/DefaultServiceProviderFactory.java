package io.gitee.nn.dependencyinjection;

import io.gitee.nn.dependencyinjection.abstractions.IServiceCollection;
import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;
import io.gitee.nn.dependencyinjection.abstractions.IServiceProviderFactory;
import io.gitee.nn.dependencyinjection.servicelookup.ServiceCollectionContainerBuilderExtensions;
import io.gitee.nn.system.ArgumentNullException;

public class DefaultServiceProviderFactory implements IServiceProviderFactory<IServiceCollection> {
    private final ServiceProviderOptions _options;

    public DefaultServiceProviderFactory() {
        this(ServiceProviderOptions.Default);
    }

    public DefaultServiceProviderFactory(ServiceProviderOptions options) {
        if (options == null) {
            throw new ArgumentNullException("options");
        }

        _options = options;
    }

    public IServiceCollection CreateBuilder(IServiceCollection services) {
        return services;
    }

    public IServiceProvider CreateServiceProvider(IServiceCollection containerBuilder) {
        return ServiceCollectionContainerBuilderExtensions.BuildServiceProvider(containerBuilder, _options);
    }
}
