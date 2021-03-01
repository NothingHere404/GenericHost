package io.gitee.nn.hosting.abstractions;

public interface IHostEnvironment {
    String getEnvironmentName();

    void setEnvironmentName(String value);


    String getApplicationName();

    void setApplicationName(String value);

    String getContentRootPath();

    void setContentRootPath(String value);

//    IFileProvider ContentRootFileProvider { get; set; }
}
