package io.gitee.nn.hosting;

import io.gitee.nn.hosting.abstractions.HostBuilderContext;

interface IConfigureContainerAdapter {
    void ConfigureContainer(HostBuilderContext hostContext, Object containerBuilder);
}
