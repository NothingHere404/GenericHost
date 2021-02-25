package io.gitee.nn.hosting;

import io.gitee.nn.hosting.abstractions.IHostEnvironment;

public class HostingEnvironment implements IHostEnvironment {
    public String contentRootPath;
    private String environmentName;
    private String applicationName;

    @Override
    public String getEnvironmentName() {
        return environmentName;
    }

    @Override
    public void setEnvironmentName(String value) {
        environmentName = value;
    }

    @Override
    public String getApplicationName() {
        return applicationName;
    }

    @Override
    public void setApplicationName(String value) {
        applicationName = value;
    }

    @Override
    public String getContentRootPath() {
        return contentRootPath;
    }

    @Override
    public void setContentRootPath(String value) {
        contentRootPath = value;
    }
}
