package io.github.nn;

import io.gitee.nn.hosting.abstractions.IHost;

import java.util.concurrent.ExecutionException;

public class IHostExtensions {
    public static void Run(IHost host) throws ExecutionException, InterruptedException {
        host.StartAsync().get();
    }
}
