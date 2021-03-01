package io.gitee.nn.configuration;

import io.gitee.nn.configuration.abstractions.IConfigurationBuilder;
import io.gitee.nn.configuration.abstractions.IConfigurationProvider;
import io.gitee.nn.configuration.abstractions.IConfigurationRoot;
import io.gitee.nn.configuration.abstractions.IConfigurationSource;
import io.gitee.nn.system.ArgumentNullException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConfigurationBuilder implements IConfigurationBuilder {
    private final List<IConfigurationSource> sources = new ArrayList<>();
    private final Map<String, Object> properties = new HashMap<>();

    @Override
    public Map<String, Object> getProperties() {
        return properties;
    }

    @Override
    public List<IConfigurationSource> getSources() {
        return sources;
    }

    @Override
    public IConfigurationBuilder Add(IConfigurationSource source) {
        if (source == null) {
            throw new ArgumentNullException("source");
        }

        sources.add(source);
        return this;
    }

    @Override
    public IConfigurationRoot Build() {
        List<IConfigurationProvider> providers = new ArrayList<>();
        for (IConfigurationSource source : sources) {
            IConfigurationProvider provider = source.Build(this);
            providers.add(provider);
        }
        return new ConfigurationRoot(providers);
    }
}
