package io.github.nn.gui;

import javafx.scene.layout.BorderPane;
import javafx.scene.web.WebView;

public class MainView extends BorderPane {
    public MainView() {
        WebView webView = new WebView();
        setCenter(webView);
        webView.getEngine().load("http://localhost:9900");
    }
}
