package io.gitee.nn.configuration;

import io.gitee.nn.system.ArgumentNullException;
import io.gitee.nn.system.KeyValuePair;

import java.util.Iterator;

public class MemoryConfigurationProvider extends ConfigurationProvider implements Iterable<KeyValuePair<String, String>> {
    private final MemoryConfigurationSource source;

    public MemoryConfigurationProvider(MemoryConfigurationSource source) {
        if (source == null) {
            throw new ArgumentNullException("source");
        }
        this.source = source;

        if (source.getInitialData() != null) {
            for (KeyValuePair<String, String> pair : source.getInitialData()) {
                getData().put(pair.getKey(), pair.getValue());
            }
        }
    }

    public void Add(String key, String value) {
        getData().put(key, value);
    }

    @Override
    public Iterator<KeyValuePair<String, String>> iterator() {
        return getData().entrySet().stream().map(it -> new KeyValuePair<>(it.getKey(), it.getValue())).iterator();
    }
}
