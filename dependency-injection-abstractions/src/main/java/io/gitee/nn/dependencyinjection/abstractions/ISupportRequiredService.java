package io.gitee.nn.dependencyinjection.abstractions;

import java.util.List;

public interface ISupportRequiredService {
    <T> T GetRequiredService(Class<T> serviceType);

    <T> List<T> GetRequiredService(Class<? extends List> serviceType, Class<T> itemType);
}
