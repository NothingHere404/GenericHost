package io.gitee.nn.dependencyinjection.abstractions;

import java.util.List;

public interface IServiceProvider {
    <T> T GetService(Class<T> serviceType);

    <T> List<T> GetService(Class<? extends List> serviceType, Class<T> itemType);
}
