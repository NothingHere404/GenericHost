package io.gitee.nn.dependencyinjection.abstractions;

public interface IServiceScope extends AutoCloseable {
    IServiceProvider GetServiceProvider();
}
