package io.github.nn.gui;

import io.gitee.nn.hosting.abstractions.IHost;
import io.github.nn.Program;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class MainApp extends Application {
    private static IHost host;
    protected void setHost(IHost host){
        MainApp.host = host;
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        MainView mainView = host.getServices().GetService(MainView.class);
        Scene scene = new Scene(mainView,-1,-1);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    @Override
    public void stop() throws Exception {
        host.StopAsync();
    }

    public void Run() {
        launch();
    }
}
