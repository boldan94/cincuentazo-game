package com.bold.cincuentazo.controllers;

import com.bold.cincuentazo.Main;
import com.bold.cincuentazo.models.Card;
import com.bold.cincuentazo.models.Deck;
import com.bold.cincuentazo.models.Player;
import com.bold.cincuentazo.models.Table;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import java.util.HashMap;

public class GameController {
    private final Integer cardsByUser = 4;

    Table table = new Table();

    private Integer playerGame = 1;

    private HashMap<String, Image> images = new HashMap<>();
    private HashMap<Integer, Player> players = new HashMap<>();

    @FXML
    private ImageView imageCardTable;

    @FXML
    private Label labelCardTable;

    @FXML
    private Label labelHandFour;

    @FXML
    private Label labelHandOne;

    @FXML
    private Label labelHandThree;

    @FXML
    private Label labelHandTwo;

    @FXML
    private Label labelPlayerGame;

    @FXML
    private Label labelPointOnTable;

    @FXML
    void onCardSelectedFour(MouseEvent event) {

    }

    @FXML
    void onCardSelectedOne(MouseEvent event) {

    }

    @FXML
    void onCardSelectedThree(MouseEvent event) {

    }

    @FXML
    void onCardSelectedTwo(MouseEvent event) {

    }

    public void initialize(){
        initImages();
        startGame();
    }

    private void startGame(){
        System.out.println("Inicio Juego");

        // generar las cartas
        this.table.generateCards();

        // asignar carta a la mesa
        putCardOnTable(this.table.getCards().removeTopCard());

        // calcular valor de sumatoria en la mesa
        this.updatePointOnTable();

        // asignar jugadores y cartas
        int totalOponents = Main.getOponents() + 1;
        System.out.println("Oponentes "+ totalOponents);

        for (int i = 0; i < totalOponents; i++){
            String name = i==0 ? "User" : "Computer "+ i;
            Boolean human = i==0 ? true : false;
            players.put(i, new Player(name, new Deck(), human));
            // mazo de carta a asignar al jugador
            for(int j = 0; j < cardsByUser; j++){
                this.players.get(i).takeACard(this.table.getCards().removeTopCard());
            }
        }

        // debug - Cartas de jugadores
        this.players.get(0).getCardsPlayer().printCards();

        // disparar turnos por jugador
        // si es humano esperar seleccion
        // si es maquina verificar que carta puede seleccionar (suma de cada una de las cartas y de manera ramdom tira una que se pueda jugar)
    }

    private void putCardOnTable(Card card){
        this.table.setCardOnTable(card);
        this.table.setPointOnTable(this.table.getPointOnTable() + this.getValueOfCard(card.getValue()));
        this.labelCardTable.setText(card.getValue());
        this.imageCardTable.setImage(returnImageByStick(card.getSuit()));
    }

    private void initImages(){
        this.images.put("corazon", new Image(getClass().getResource("/com/bold/cincuentazo/images/corazon.png").toExternalForm()));
        this.images.put("diamante", new Image(getClass().getResource("/com/bold/cincuentazo/images/diamante.png").toExternalForm()));
        this.images.put("pica", new Image(getClass().getResource("/com/bold/cincuentazo/images/pica.png").toExternalForm()));
        this.images.put("trebol", new Image(getClass().getResource("/com/bold/cincuentazo/images/trebol.png").toExternalForm()));
    }

    private Image returnImageByStick(String suit){
        return this.images.get(suit);
    }

    private void updatePointOnTable(){
        this.labelPointOnTable.setText(String.valueOf(this.table.getPointOnTable()));
    }

    private Integer getValueOfCard(String value){
        switch (value){
            case "2", "3", "4", "5", "6", "7", "8", "10":
                return Integer.valueOf(value);
            case "J", "Q", "K":
                return -10;
            case "A":
                return 1;
            default: // caso de 9
                return 0;
        }
    }



}
