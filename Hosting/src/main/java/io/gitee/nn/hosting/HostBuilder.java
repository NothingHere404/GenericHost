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
import io.gitee.nn.dependencyinjection.abstractions.extensions.ServiceCollectionServiceExtensions;
import io.gitee.nn.hosting.abstractions.*;
import io.gitee.nn.system.ArgumentNullException;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

public class HostBuilder implements IHostBuilder {
    private List<Consumer<IConfigurationBuilder>> configureHostConfigActions = new ArrayList<>();
    private List<BiConsumer<HostBuilderContext, IConfigurationBuilder>> configureAppConfigActions = new ArrayList<>();
    private List<BiConsumer<HostBuilderContext, IServiceCollection>> configureServicesActions = new ArrayList<>();
    private List<IConfigureContainerAdapter> configureContainerActions = new ArrayList<>();
    private IServiceFactoryAdapter serviceProviderFactory = new ServiceFactoryAdapter<IServiceCollection>(new DefaultServiceProviderFactory());
    private boolean hostBuilt;
    private IConfiguration hostConfiguration;
    private IConfiguration appConfiguration;
    private HostBuilderContext hostBuilderContext;
    private HostingEnvironment hostingEnvironment;
    private IServiceProvider appServices;

    private Map<Object, Object> properties = new HashMap<>();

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
        configureContainerActions.add(new ConfigureContainerAdapter<TContainerBuilder>(configureDelegate));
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

        return ServiceProviderServiceExtensions.GetRequiredService(appServices, IHost.class);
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
        hostingEnvironment.setEnvironmentName(Objects.requireNonNullElse(environmentName, Environments.Production));
        hostingEnvironment.setContentRootPath(".");

        if (hostingEnvironment.getApplicationName() == null || hostingEnvironment.getApplicationName().isEmpty()) {
            // Note GetEntryAssembly returns null for the net4x console test runner.
            hostingEnvironment.setApplicationName("DefaultApplicationName");
        }
        // todo fileprovider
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
        ServiceCollectionServiceExtensions.AddSingleton(services, IHostEnvironment.class, hostingEnvironment);
        ServiceCollectionServiceExtensions.AddSingleton(services, hostBuilderContext.getClass(), hostBuilderContext);
        ServiceCollectionServiceExtensions.AddSingleton(services, IConfiguration.class, serviceProvider -> appConfiguration);

        ServiceCollectionServiceExtensions.AddSingleton(services, IHost.class, serviceProvider -> new HostImpl(appServices));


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
