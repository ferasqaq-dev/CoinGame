package com.example.coingame;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.*;
import javafx.scene.*;

public class Main extends Application {

    public void start(Stage stage){
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/coingame/GUI.fxml"));
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}

