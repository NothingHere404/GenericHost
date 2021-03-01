package io.github.nn;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Scene mainScene = Program.host.getServices().GetService(MainScene.class);
        primaryStage.setScene(mainScene);
        primaryStage.show();
    }
}
