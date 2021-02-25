package io.gitee.nn.configuration.abstractions;

public interface IConfigurationSource {
    IConfigurationProvider Build(IConfigurationBuilder builder);
}
