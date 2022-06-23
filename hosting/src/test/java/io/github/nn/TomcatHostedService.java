package io.github.nn;

import io.gitee.nn.hosting.abstractions.IHostedService;
import org.apache.catalina.*;
import org.apache.catalina.connector.Connector;
import org.apache.catalina.startup.Tomcat;
import org.apache.tomcat.util.http.fileupload.FileUtils;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.Writer;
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

//                context.addLifecycleListener((LifecycleListener) Class.forName(tomcat.getHost().getConfigClass()).getDeclaredConstructor().newInstance());
                context.addLifecycleListener(new LifecycleListener() {
                    @Override
                    public void lifecycleEvent(LifecycleEvent event) {
                        if (event.getLifecycle().getState() == LifecycleState.STARTING_PREP){
                            try {
                                new WebAppInitializer().onStartup(context.getServletContext());
                            }catch (Throwable e){
                                e.printStackTrace();
                            }
                        }
                    }
                });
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
