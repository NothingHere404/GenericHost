package io.gitee.nn.configuration.abstractions;

import java.util.List;

public interface IConfiguration {
    String get(String key);

    void set(String key, String value);

    IConfigurationSection GetSection(String key);

    List<IConfigurationSection> GetChildren();

//    IChangeToken GetReloadToken();
}
