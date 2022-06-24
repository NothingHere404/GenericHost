package io.gitee.nn.hosting;

import io.gitee.nn.configuration.ConfigurationBuilder;
import io.gitee.nn.configuration.MemoryConfigurationBuilderExtensions;
import io.gitee.nn.configuration.abstractions.IConfiguration;
import io.gitee.nn.configuration.abstractions.IConfigurationBuilder;
import io.gitee.nn.dependencyinjection.DefaultServiceProviderFactory;
import io.gitee.nn.dependencyinjection.ServiceCollection;
import io.gitee.nn.dependencyinjection.abstractions.IServiceCollection;
import io.gitee.nn.dependencyinjection.abstractions.IServiceProvider;
import io.gitee.nn.dependencyinjection.abstractions.IServiceProviderFactory;
import io.gitee.nn.dependencyinjection.abstractions.ServiceProviderServiceExtensions;
import io.gitee.nn.dependencyinjection.extensions.ServiceCollectionServiceExtensions;
import io.gitee.nn.hosting.abstractions.*;
import io.gitee.nn.system.ArgumentNullException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

public class HostBuilder implements IHostBuilder {
    private final List<Consumer<IConfigurationBuilder>> configureHostConfigActions = new ArrayList<>();
    private final List<BiConsumer<HostBuilderContext, IConfigurationBuilder>> configureAppConfigActions = new ArrayList<>();
    private final List<BiConsumer<HostBuilderContext, IServiceCollection>> configureServicesActions = new ArrayList<>();
    private final List<IConfigureContainerAdapter> configureContainerActions = new ArrayList<>();
    private final Map<Object, Object> properties = new HashMap<>();
    private IServiceFactoryAdapter serviceProviderFactory = new ServiceFactoryAdapter<>(new DefaultServiceProviderFactory());
    private boolean hostBuilt;
    private IConfiguration hostConfiguration;
    private IConfiguration appConfiguration;
    private HostBuilderContext hostBuilderContext;
    private HostingEnvironment hostingEnvironment;
    private IServiceProvider appServices;

    @Override
    public Map<Object, Object> getProperties() {
        return properties;
    }

    public IHostBuilder ConfigureHostConfiguration(Consumer<IConfigurationBuilder> configureDelegate) {
        if (configureDelegate == null) {
            throw new ArgumentNullException("configureDelegate");
        }
        configureHostConfigActions.add(configureDelegate);
        return this;
    }

    public IHostBuilder ConfigureAppConfiguration(BiConsumer<HostBuilderContext, IConfigurationBuilder> configureDelegate) {
        if (configureDelegate == null)
            throw new ArgumentNullException("configureDelegate");
        configureAppConfigActions.add(configureDelegate);
        return this;
    }

    public IHostBuilder ConfigureServices(BiConsumer<HostBuilderContext, IServiceCollection> configureDelegate) {
        if (configureDelegate == null)
            throw new ArgumentNullException("configureDelegate");
        configureServicesActions.add(configureDelegate);
        return this;
    }

    public <TContainerBuilder> IHostBuilder UseServiceProviderFactory(IServiceProviderFactory<TContainerBuilder> factory) {
        if (factory == null)
            throw new ArgumentNullException("factory");
        serviceProviderFactory = new ServiceFactoryAdapter<>(factory);
        return this;
    }

    public <TContainerBuilder> IHostBuilder UseServiceProviderFactory(Function<HostBuilderContext, IServiceProviderFactory<TContainerBuilder>> factory) {
        if (factory == null) {
            throw new ArgumentNullException("factory");
        }
        serviceProviderFactory = new ServiceFactoryAdapter<>(() -> hostBuilderContext, factory);
        return this;
    }

    public <TContainerBuilder> IHostBuilder ConfigureContainer(BiConsumer<HostBuilderContext, TContainerBuilder> configureDelegate) {
        if (configureDelegate == null)
            throw new ArgumentNullException("configureDelegate");
        configureContainerActions.add(new ConfigureContainerAdapter<>(configureDelegate));
        return this;
    }

    @Override
    public IHost Build() {
        if (hostBuilt) {
            throw new IllegalStateException("BuildCalled");
        }
        hostBuilt = true;

        BuildHostConfiguration();
        CreateHostingEnvironment();
        CreateHostBuilderContext();
        BuildAppConfiguration();
        CreateServiceProvider();

        return ServiceProviderServiceExtensions.withProvider(appServices).GetRequiredService(IHost.class);
    }

    private void BuildHostConfiguration() {
        IConfigurationBuilder configBuilder = MemoryConfigurationBuilderExtensions.AddInMemoryCollection(new ConfigurationBuilder());
        for (Consumer<IConfigurationBuilder> buildAction : configureHostConfigActions) {
            buildAction.accept(configBuilder);
        }
        this.hostConfiguration = configBuilder.Build();
    }

    private void CreateHostingEnvironment() {
        hostingEnvironment = new HostingEnvironment();
        hostingEnvironment.setApplicationName(hostConfiguration.get(HostDefaults.ApplicationKey));
        String environmentName = hostConfiguration.get(HostDefaults.EnvironmentKey);
        if (environmentName == null) {
            environmentName = Environments.Production;
        }
        hostingEnvironment.setEnvironmentName(environmentName);
        hostingEnvironment.setContentRootPath(".");

        if (hostingEnvironment.getApplicationName() == null || hostingEnvironment.getApplicationName().isEmpty()) {
            // Note GetEntryAssembly returns null for the net4x console test runner.
            hostingEnvironment.setApplicationName("DefaultApplicationName");
        }
        // todo fileProvider
//        hostingEnvironment.ContentRootFileProvider = new PhysicalFileProvider(hostingEnvironment.getContentRootPath());
    }

    private void CreateHostBuilderContext() {
        hostBuilderContext = new HostBuilderContext(getProperties());
        hostBuilderContext.setHostEnvironment(hostingEnvironment);
        hostBuilderContext.setConfiguration(hostConfiguration);
    }

    private void BuildAppConfiguration() {
        // todo fileProvider
        IConfigurationBuilder configBuilder = new ConfigurationBuilder();
//                .SetBasePath(hostingEnvironment.getContentRootPath())
//                .AddConfiguration(hostConfiguration, true);

        for (BiConsumer<HostBuilderContext, IConfigurationBuilder> buildAction : configureAppConfigActions) {
            buildAction.accept(hostBuilderContext, configBuilder);
        }
        appConfiguration = configBuilder.Build();
        hostBuilderContext.setConfiguration(appConfiguration);
    }

    private void CreateServiceProvider() {
        IServiceCollection services = new ServiceCollection();
        ServiceCollectionServiceExtensions.withServices(services)
                .AddSingleton(IHostEnvironment.class, hostingEnvironment)
                .AddSingleton(HostBuilderContext.class, hostBuilderContext)
                .AddSingleton(IConfiguration.class, (Function<IServiceProvider, IConfiguration>) serviceProvider -> appConfiguration)
                .AddSingleton(IHost.class, (Function<IServiceProvider, IHost>) serviceProvider -> new HostImpl(appServices));


        for (BiConsumer<HostBuilderContext, IServiceCollection> configureServicesAction : configureServicesActions) {
            configureServicesAction.accept(hostBuilderContext, services);
        }

        Object containerBuilder = serviceProviderFactory.CreateBuilder(services);

        for (IConfigureContainerAdapter containerAction : configureContainerActions) {
            containerAction.ConfigureContainer(hostBuilderContext, containerBuilder);
        }

        appServices = serviceProviderFactory.CreateServiceProvider(containerBuilder);
        if (appServices == null) {
            throw new IllegalStateException("NullIServiceProvider");
        }

        appServices.GetService(IConfiguration.class);
    }
}
