package io.github.nn.gui;

import io.github.nn.IOption;

public class JavaFxHostOption implements IOption<JavaFxHostOption> {
    private String hostName;

    @Override
    public JavaFxHostOption getValue() {
        return this;
    }

    public String getHostName() {
        return hostName;
    }

    public void setHostName(String hostName) {
        this.hostName = hostName;
    }
}
