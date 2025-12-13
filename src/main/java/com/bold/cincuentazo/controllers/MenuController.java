package com.bold.cincuentazo.controllers;

import com.bold.cincuentazo.Main;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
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
    void onStartGame(ActionEvent event) {
        if(Main.getOponents() == null){
            this.showError("Por favor seleccione la cantidad de oponentes");
        }else{
            try {
                Main.getNavigation().showGame();
            } catch (IOException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("No se pudo iniciar el juego");
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
        }
    }

    @FXML
    void onShowInstruction(MouseEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Instrucciones - Cincuentazo");
        alert.setHeaderText("Reglas básicas del juego");
        alert.setContentText(
                "Objetivo: Mantener la suma en mesa <= 50.\n\n" +
                "Valores:\n" +
                "- 2–8 y 10: suman su número.\n" +
                "- 9: no suma ni resta.\n" +
                "- J, Q, K: restan 10.\n" +
                "- A: suma 10 si cabe, de lo contrario 1, si no cabe ninguna, no se puede jugar.\n\n" +
                "Flujo:\n" +
                "1) Se reparten 4 cartas a cada jugador.\n" +
                "2) Se pone una carta inicial en la mesa.\n" +
                "3) En tu turno juegas una carta válida y robas para volver a 4.\n" +
                "4) Si no tienes jugadas válidas, quedas eliminado.\n" +
                "5) Gana el último jugador en pie."
        );
        alert.showAndWait();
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
