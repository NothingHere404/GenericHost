package io.gitee.nn.hosting;

import io.gitee.nn.hosting.abstractions.HostBuilderContext;
import io.gitee.nn.system.ArgumentNullException;

import java.util.function.BiConsumer;

class ConfigureContainerAdapter<TContainerBuilder> implements IConfigureContainerAdapter {
    private final BiConsumer<HostBuilderContext, TContainerBuilder> action;

    public ConfigureContainerAdapter(BiConsumer<HostBuilderContext, TContainerBuilder> action) {
        if (action == null) {
            throw new ArgumentNullException("action");
        }
        this.action = action;
    }

    @Override
    public void ConfigureContainer(HostBuilderContext hostContext, Object containerBuilder) {
        action.accept(hostContext, (TContainerBuilder) containerBuilder);
    }
}
