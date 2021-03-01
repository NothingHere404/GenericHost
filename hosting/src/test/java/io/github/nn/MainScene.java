package io.github.nn;

import javafx.scene.Scene;

public class MainScene extends Scene {
    private final MainView mainView;

    public MainScene(MainView mainView) {
        super(mainView, 800, 600);
        this.mainView = mainView;
    }
}
