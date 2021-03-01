package io.gitee.nn.configuration;

import io.gitee.nn.configuration.abstractions.IConfigurationBuilder;
import io.gitee.nn.configuration.abstractions.IConfigurationProvider;
import io.gitee.nn.configuration.abstractions.IConfigurationSource;
import io.gitee.nn.system.KeyValuePair;

import java.util.List;

public class MemoryConfigurationSource implements IConfigurationSource {
    private List<KeyValuePair<String, String>> initialData;

    public List<KeyValuePair<String, String>> getInitialData() {
        return initialData;
    }

    public void setInitialData(List<KeyValuePair<String, String>> initialData) {
        this.initialData = initialData;
    }

    @Override
    public IConfigurationProvider Build(IConfigurationBuilder builder) {
        return new MemoryConfigurationProvider(this);
    }
}
