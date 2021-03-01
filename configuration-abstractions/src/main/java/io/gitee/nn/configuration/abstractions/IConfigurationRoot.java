package io.gitee.nn.configuration.abstractions;

import java.util.List;

public interface IConfigurationRoot extends IConfiguration {
    void Reload();

    List<IConfigurationProvider> getProviders();
}
