package com.example.agpoon_hxhactivityoop;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("/com/example/agpoon_hxhactivityoop/View/home-view.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hunter x Hunter NEN Types");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}