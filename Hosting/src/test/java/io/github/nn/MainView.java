package io.github.nn;

import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebView;

public class MainView extends VBox {
    public MainView(){
        WebView webView= new WebView();
        getChildren().add(new Button("Button1"));
        getChildren().add(webView);
        webView.getEngine().load("https://www.baidu.com");
    }
}
