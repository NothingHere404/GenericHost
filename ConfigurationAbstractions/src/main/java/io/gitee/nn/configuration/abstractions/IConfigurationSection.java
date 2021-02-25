package io.gitee.nn.configuration.abstractions;

public interface IConfigurationSection extends IConfiguration {
    String getKey();

    String getPath();

    String getValue();

    void setValue(String value);
}
