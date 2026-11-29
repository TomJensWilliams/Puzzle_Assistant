package io.github.tomjenswilliams.puzzleassistant;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

import javafx.application.Application;
import javafx.stage.Stage;

public class PuzzleAssistantApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException{
        FXMLLoader loader = new FXMLLoader(
            PuzzleAssistantApplication.class.getResource(
                "/io/github/tomjenswilliams/puzzleassistant/home/view/home-view.fxml"
            )
        );

        Scene scene = new Scene(loader.load(), 800, 600);

        primaryStage.setTitle("Puzzle Assistant");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}