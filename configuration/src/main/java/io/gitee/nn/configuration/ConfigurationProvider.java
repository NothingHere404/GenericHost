package io.gitee.nn.configuration;

import io.gitee.nn.configuration.abstractions.ConfigurationPath;
import io.gitee.nn.configuration.abstractions.IConfigurationProvider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class ConfigurationProvider implements IConfigurationProvider {
    private Map<String, String> Data;

    protected ConfigurationProvider() {
        Data = new HashMap<>();
    }

    private static String Segment(String key, int prefixLength) {
        int indexOf = key.indexOf(ConfigurationPath.KeyDelimiter, prefixLength);
        return indexOf < 0 ? key.substring(prefixLength) : key.substring(prefixLength, indexOf - prefixLength);
    }

    protected Map<String, String> getData() {
        return Data;
    }

    protected void setData(Map<String, String> data) {
        Data = data;
    }

    @Override
    public boolean TryGet(String key, List<String> value) {
        String realValue = Data.get(key);
        if (realValue != null) {
            value.add(realValue);
            return true;
        }
        return false;
    }

    @Override
    public void Set(String key, String value) {
        Data.put(key, value);
    }

    @Override
    public void Load() {

    }

    @Override
    public List<String> GetChildKeys(List<String> earlierKeys, String parentPath) {
        List<String> results = new ArrayList<>();

        if (parentPath == null) {
            for (Map.Entry<String, String> kv : Data.entrySet()) {
                results.add(Segment(kv.getKey(), 0));
            }
        } else {
            for (Map.Entry<String, String> kv : Data.entrySet()) {
                if (kv.getKey().length() > parentPath.length() &&
                        kv.getKey().startsWith(parentPath) &&
                        kv.getKey().charAt(parentPath.length()) == ':') {
                    results.add(Segment(kv.getKey(), parentPath.length() + 1));
                }
            }
        }

        return results;
    }

    @Override
    public String toString() {
        return getClass().getName();
    }
}
