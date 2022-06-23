package io.github.nn;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class MainApp extends Application {
    private static final List<Runnable> onClose = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) throws Exception {
        Scene mainScene = Program.host.getServices().GetService(MainScene.class);
        primaryStage.setScene(mainScene);
        primaryStage.show();
    }

    public void addOnClose(Runnable runnable) {
        onClose.add(runnable);
    }

    @Override
    public void stop() throws Exception {
        if (Platform.isFxApplicationThread()) {
            for (Runnable runnable : onClose) {
                runnable.run();
            }
        } else {
            Platform.runLater(() -> {
                for (Runnable runnable : onClose) {
                    runnable.run();
                }
            });
        }
    }

    public void Run() {
        launch();
    }
}
