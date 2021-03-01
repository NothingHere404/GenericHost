package io.gitee.nn.configuration;

import io.gitee.nn.configuration.abstractions.ConfigurationPath;
import io.gitee.nn.configuration.abstractions.IConfigurationRoot;
import io.gitee.nn.configuration.abstractions.IConfigurationSection;
import io.gitee.nn.system.ArgumentNullException;

import java.util.ArrayList;
import java.util.List;

public class ConfigurationSection implements IConfigurationSection {
    private final IConfigurationRoot root;
    private final String path;
    private String key;

    public ConfigurationSection(IConfigurationRoot root, String path)
    {
        if (root == null)
        {
            throw new ArgumentNullException("root");
        }

        if (path == null)
        {
            throw new ArgumentNullException("path");
        }

        this.root = root;
        this.path = path;
    }

    @Override
    public String getPath() {
        return path;
    }

    @Override
    public String getKey() {
        if (key!=null){
            key = ConfigurationPath.GetSectionKey(path);
        }
        return key;
    }

    @Override
    public String getValue() {
        return root.get(path);
    }

    @Override
    public void setValue(String value) {
        root.set(path,value);
    }

    @Override
    public String get(String key) {
        return root.get(ConfigurationPath.Combine(path,key));
    }

    @Override
    public void set(String key, String value) {
        root.set(ConfigurationPath.Combine(path,key),value);
    }

    @Override
    public IConfigurationSection GetSection(String key) {
        return root.GetSection(key);
    }

    @Override
    public List<IConfigurationSection> GetChildren() {
        return new ArrayList<>();
//        return root.GetChildrenImplementation(path);
    }
}
