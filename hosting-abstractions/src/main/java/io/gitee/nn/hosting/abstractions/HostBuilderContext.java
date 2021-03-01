package io.gitee.nn.hosting.abstractions;

import io.gitee.nn.configuration.abstractions.IConfiguration;
import io.gitee.nn.system.ArgumentNullException;

import java.util.Map;

public class HostBuilderContext {
    public Map<Object, Object> properties;
    private IConfiguration configuration;
    private IHostEnvironment hostEnvironment;

    public HostBuilderContext(Map<Object, Object> properties) {
        if (properties == null) {
            throw new ArgumentNullException("properties");
        }
        this.properties = properties;
    }

    public Map<Object, Object> getProperties() {
        return properties;
    }

    public IConfiguration getConfiguration() {
        return configuration;
    }

    public void setConfiguration(IConfiguration configuration) {
        this.configuration = configuration;
    }

    public IHostEnvironment getHostEnvironment() {
        return hostEnvironment;
    }

    public void setHostEnvironment(IHostEnvironment hostEnvironment) {
        this.hostEnvironment = hostEnvironment;
    }
}
