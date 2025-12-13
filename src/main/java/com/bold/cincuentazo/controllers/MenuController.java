package com.bold.cincuentazo.controllers;

import com.bold.cincuentazo.Main;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class MenuController {

    @FXML
    private Button btnOneOponent;

    @FXML
    private Button btnThreeOponent;

    @FXML
    private Button btnTwoOponent;

    @FXML
    private Button startGame;

    @FXML
    private Label errorLabel;

    public void initialize(){
        this.errorLabel.setVisible(false);
        Main.setOponents(null);
    }

    @FXML
    void onHandleOneOponent(ActionEvent event) {
        btnTwoOponent.getStyleClass().remove("selected");
        btnThreeOponent.getStyleClass().remove("selected");
        btnOneOponent.getStyleClass().add("selected");

        Main.setOponents(1);
    }

    @FXML
    void onHandleTwoOponent(ActionEvent event) {
        btnOneOponent.getStyleClass().remove("selected");
        btnTwoOponent.getStyleClass().add("selected");
        btnThreeOponent.getStyleClass().remove("selected");
        Main.setOponents(2);
    }

    @FXML
    void onHandleThreeOponent(ActionEvent event) {
        btnOneOponent.getStyleClass().remove("selected");
        btnTwoOponent.getStyleClass().remove("selected");
        btnThreeOponent.getStyleClass().add("selected");
        Main.setOponents(3);
    }


    @FXML
    void onStartGame(ActionEvent event) throws IOException {
        if(Main.getOponents() == null){
            this.showError("Por favor seleccione la cantidad de oponentes");
        }else{
            Main.getNavigation().showGame();
        }
    }

    @FXML
    void onShowInstruction(MouseEvent event) {

    }

    private void showError(String msg){
        this.errorLabel.setText(msg);
        this.errorLabel.setVisible(true);
        // implementacion de thread
        // coloco timer de 3 segundos con un hilo para luego ocultar el mensaje sin bloquear la interfaz
        TaskController taskController = new TaskController();
        taskController.startTask(()->{
            this.errorLabel.setVisible(false);
        }, 3000);
    }
}
