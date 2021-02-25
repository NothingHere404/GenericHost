package io.gitee.nn.configuration;

import io.gitee.nn.configuration.abstractions.IConfigurationProvider;
import io.gitee.nn.configuration.abstractions.IConfigurationRoot;
import io.gitee.nn.configuration.abstractions.IConfigurationSection;
import io.gitee.nn.system.ArgumentNullException;

import java.util.ArrayList;
import java.util.List;

public class ConfigurationRoot implements IConfigurationRoot, AutoCloseable {
    private final List<IConfigurationProvider> providers;
    private final List<AutoCloseable> changeTokenRegistrations;
//    private ConfigurationReloadToken _changeToken = new ConfigurationReloadToken();

    public ConfigurationRoot(List<IConfigurationProvider> providers) {
        if (providers == null)
            throw new ArgumentNullException("providers");

        this.providers = providers;
        changeTokenRegistrations = new ArrayList<>();
        for (IConfigurationProvider provider : providers) {
            provider.Load();
            changeTokenRegistrations.add(() -> RaiseChanged());
        }
    }

    @Override
    public List<IConfigurationProvider> getProviders() {
        return providers;
    }

    @Override
    public String get(String key) {
        for (int index = providers.size() - 1; index > 0; index--) {
            IConfigurationProvider provider = providers.get(index);
            List<String> value = new ArrayList<>();
            if (provider.TryGet(key, value)) {
                return value.get(0);
            }
        }
        return null;
    }

    @Override
    public void set(String key, String value) {
        if (providers.size() == 0) {
            throw new IllegalStateException("Error_NoSources");
        }

        for (IConfigurationProvider provider : providers) {
            provider.Set(key, value);
        }
    }

    @Override
    public List<IConfigurationSection> GetChildren() {
        return new ArrayList<>();
//        return this.GetChildrenImplementation(null);
    }

    @Override
    public IConfigurationSection GetSection(String key) {
        return new ConfigurationSection(this, key);
    }

    @Override
    public void Reload() {
        for (IConfigurationProvider provider : providers) {
            provider.Load();
        }
        RaiseChanged();
    }

    private void RaiseChanged() {
        // todo
//        ConfigurationReloadToken previousToken = Interlocked.Exchange(ref _changeToken, new ConfigurationReloadToken());
//        previousToken.OnReload();
    }

    @Override
    public void close() throws Exception {
        // dispose change token registrations
        for (AutoCloseable registration : changeTokenRegistrations) {
            registration.close();
        }

        // dispose providers
        for (IConfigurationProvider provider : providers) {
            if (provider instanceof AutoCloseable) {
                ((AutoCloseable) provider).close();
            }
        }
    }
}
