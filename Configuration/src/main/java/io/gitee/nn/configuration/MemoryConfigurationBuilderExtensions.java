package io.gitee.nn.configuration;

import io.gitee.nn.configuration.abstractions.IConfigurationBuilder;
import io.gitee.nn.system.ArgumentNullException;
import io.gitee.nn.system.KeyValuePair;

import java.util.List;

public class MemoryConfigurationBuilderExtensions {
    public static IConfigurationBuilder AddInMemoryCollection(IConfigurationBuilder configurationBuilder) {
        if (configurationBuilder == null) {
            throw new ArgumentNullException("configurationBuilder");
        }

        configurationBuilder.Add(new MemoryConfigurationSource());
        return configurationBuilder;
    }

    public static IConfigurationBuilder AddInMemoryCollection(
            IConfigurationBuilder configurationBuilder,
            List<KeyValuePair<String, String>> initialData) {
        if (configurationBuilder == null) {
            throw new ArgumentNullException("configurationBuilder");
        }

        MemoryConfigurationSource source = new MemoryConfigurationSource();
        source.setInitialData(initialData);
        configurationBuilder.Add(source);
        return configurationBuilder;
    }
}
