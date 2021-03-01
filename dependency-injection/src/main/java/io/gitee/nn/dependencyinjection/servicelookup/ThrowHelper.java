package io.gitee.nn.dependencyinjection.servicelookup;

class ThrowHelper {
    static void ThrowObjectDisposedException() {
        throw new RuntimeException("IServiceProvider 已被销毁");
    }
}
