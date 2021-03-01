package io.gitee.nn.configuration.abstractions;

import java.util.List;
import java.util.Map;

public interface IConfigurationBuilder {
    Map<String, Object> getProperties();

    List<IConfigurationSource> getSources();

    IConfigurationBuilder Add(IConfigurationSource source);

    IConfigurationRoot Build();
}
