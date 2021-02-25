package io.gitee.nn.configuration.abstractions;

import java.util.List;

public interface IConfigurationProvider {
    boolean TryGet(String key, List<String> value);

    void Set(String key, String value);

//    IChangeToken GetReloadToken();

    void Load();

    List<String> GetChildKeys(List<String> earlierKeys, String parentPath);
}
