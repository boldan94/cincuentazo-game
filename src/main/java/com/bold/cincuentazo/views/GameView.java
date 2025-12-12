package com.bold.cincuentazo.views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;

import java.io.IOException;

public class GameView extends Stage {

    private Parent view;

    public GameView() throws IOException {
        FXMLLoader mainLoader = new FXMLLoader(getClass().getResource("/com/bold/cincuentazo/game.fxml"));
        Parent root = mainLoader.load();
        this.view = root;
    }

    public Parent getView() {
        return this.view;
    }
}
