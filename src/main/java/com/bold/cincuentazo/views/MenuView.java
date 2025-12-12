package com.bold.cincuentazo.views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuView extends Stage {

    private Parent view;

    public MenuView() throws IOException {
        FXMLLoader mainLoader = new FXMLLoader(getClass().getResource("/com/bold/cincuentazo/menu.fxml"));
        Parent root = mainLoader.load();
        this.view = root;
    }

    public Parent getView(){
        return this.view;
    }
}
