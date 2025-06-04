package io.github.nn.web;

import io.gitee.nn.hosting.abstractions.IHostedService;
import io.github.nn.IOption;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.LifecycleListener;
import org.apache.catalina.connector.Connector;
import org.apache.catalina.startup.Tomcat;
import org.apache.tomcat.util.http.fileupload.FileUtils;

import java.io.File;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class TomcatHostedService implements IHostedService {
    private final IOption<TomcatOption> option;
    private Tomcat tomcat;

    public TomcatHostedService(IOption<TomcatOption> option) {
        this.option = option;
    }

    @Override
    public CompletableFuture<Void> StartAsync() {
        return CompletableFuture.runAsync(() -> {
            try {
                File tmpdir = new File(System.getProperty("java.io.tmpdir") + File.separator + "cache-" + UUID.randomUUID());
                if (tmpdir.exists()) {
                    FileUtils.forceDelete(tmpdir);
                }
                boolean unused = tmpdir.mkdirs();
                tomcat = new Tomcat();
                tomcat.setHostname("localhost");
                tomcat.setBaseDir(tmpdir.getAbsolutePath());
                tomcat.setPort(9900);

                Context context = tomcat.addContext("", tmpdir.getAbsolutePath());

                context.addLifecycleListener((LifecycleListener) Class.forName(tomcat.getHost().getConfigClass()).getDeclaredConstructor().newInstance());
//                context.addLifecycleListener(new EmbeddedWebXmlMountListener());
                Connector connector = tomcat.getConnector();
                tomcat.start();
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        });
    }

    @Override
    public CompletableFuture<Void> StopAsync() {
        return CompletableFuture.runAsync(() -> {
            try {
                tomcat.stop();
                tomcat.destroy();
            } catch (LifecycleException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
