package io.gitee.nn.dependencyinjection.servicelookup;

import io.gitee.nn.dependencyinjection.ServiceProvider;
import io.gitee.nn.dependencyinjection.ServiceProviderOptions;
import io.gitee.nn.dependencyinjection.abstractions.IServiceCollection;
import io.gitee.nn.system.ArgumentNullException;

public final class ServiceCollectionContainerBuilderExtensions {
    public static ServiceProvider BuildServiceProvider(IServiceCollection services) {
        return BuildServiceProvider(services, ServiceProviderOptions.Default);
    }

    public static ServiceProvider BuildServiceProvider(IServiceCollection services, boolean validateScopes) {
        ServiceProviderOptions options = new ServiceProviderOptions();
        options.setValidateScopes(validateScopes);
        return ServiceCollectionContainerBuilderExtensions.BuildServiceProvider(services, options);
    }

    public static ServiceProvider BuildServiceProvider(IServiceCollection services, ServiceProviderOptions options) {
        if (services == null) {
            throw new ArgumentNullException("services");
        }

        if (options == null) {
            throw new ArgumentNullException("options");
        }

        IServiceProviderEngine engine;

        engine = new RuntimeServiceProviderEngine(services);

        return new ServiceProvider(services, engine, options);
    }
}
