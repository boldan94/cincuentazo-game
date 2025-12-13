package com.bold.cincuentazo.controllers;

import com.bold.cincuentazo.Main;
import com.bold.cincuentazo.models.Card;
import com.bold.cincuentazo.models.Deck;
import com.bold.cincuentazo.models.Player;
import com.bold.cincuentazo.models.Table;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class GameController {
    private final Integer cardsByUser = 4;

    Table table = new Table();

    private Integer playerGame = 0;

    private HashMap<String, Image> images       = new HashMap<>();
    private HashMap<Integer, Player> players    = new HashMap<>();
    private Set<Integer> eliminated             = new HashSet<>();
    private Random random                       = new Random();

    @FXML
    private ImageView imageCardTable;

    @FXML
    private ImageView imageCardHandOne;

    @FXML
    private ImageView imageCardHandTwo;

    @FXML
    private ImageView imageCardHandThree;

    @FXML
    private ImageView imageCardHandFour;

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
    private VBox cardsComputer1;

    @FXML
    private VBox cardsComputer2;

    @FXML
    private VBox cardsComputer3;

    @FXML
    private Label computer1;

    @FXML
    private Label computer2;

    @FXML
    private Label computer3;

    @FXML
    void onCardSelectedOne(MouseEvent event) {
        onHumanCardSelected(0);
    }

    @FXML
    void onCardSelectedTwo(MouseEvent event) {
        onHumanCardSelected(1);
    }

    @FXML
    void onCardSelectedThree(MouseEvent event) {
        onHumanCardSelected(2);
    }
    @FXML
    void onCardSelectedFour(MouseEvent event) {
        System.out.println("Presionada");
        onHumanCardSelected(3);
    }

    public void initialize(){
        initImages();
        hiddenPlayers();
        enableClickThroughOnHandImages();
        startGame();
    }

    private void startGame(){
        System.out.println("Inicio Juego");

        // generar las cartas
        this.table.generateCards();

        // asignar carta a la mesa
        putCardOnTable(this.table.getCards().removeTopCard());

        // actualizar valor de sumatoria en la mesa
        this.updateUIPointOnTable();

        // asignar jugadores y cartas
        int totalOponents = Main.getOponents() + 1;
        System.out.println("\nOponentes "+ totalOponents);

        for (int i = 0; i < totalOponents; i++){
            String name = i==0 ? "User" : "Computer "+ i;
            Boolean human = i==0 ? true : false;
            players.put(i, new Player(name, new Deck(), human));
            // mazo de carta a asignar al jugador
            for(int j = 0; j < cardsByUser; j++){
                this.players.get(i).takeACard(this.table.getCards().removeTopCard());
            }
            // debug - Cartas de jugadores
            System.out.println("\n Cards of: "+ this.players.get(i).getName());
            this.players.get(i).getCardsPlayer().printCards();

            // muestro jugadores
            switch(i){
                case 1:
                    computer1.setVisible(true);
                    cardsComputer1.setVisible(true);
                break;
                case 2:
                    computer2.setVisible(true);
                    cardsComputer2.setVisible(true);
                break;
                case 3:
                    computer3.setVisible(true);
                    cardsComputer3.setVisible(true);
                break;
            }
        }

        // actualizar UI inicial y preparar turnos
        refreshUserHandView();
        updateTurnLabel();
        updatePlayableForHuman();
        computerPlayerTurn();
    }

    private void hiddenPlayers(){
        computer1.setVisible(false);
        computer2.setVisible(false);
        computer3.setVisible(false);
        cardsComputer1.setVisible(false);
        cardsComputer2.setVisible(false);
        cardsComputer3.setVisible(false);
    }
    private void enableClickThroughOnHandImages(){
        if (imageCardHandOne != null) imageCardHandOne.setMouseTransparent(true);
        if (imageCardHandTwo != null) imageCardHandTwo.setMouseTransparent(true);
        if (imageCardHandThree != null) imageCardHandThree.setMouseTransparent(true);
        if (imageCardHandFour != null) imageCardHandFour.setMouseTransparent(true);
    }
    private void initImages(){
        this.images.put("corazon", new Image(getClass().getResource("/com/bold/cincuentazo/images/corazon.png").toExternalForm()));
        this.images.put("diamante", new Image(getClass().getResource("/com/bold/cincuentazo/images/diamante.png").toExternalForm()));
        this.images.put("pica", new Image(getClass().getResource("/com/bold/cincuentazo/images/pica.png").toExternalForm()));
        this.images.put("trebol", new Image(getClass().getResource("/com/bold/cincuentazo/images/trebol.png").toExternalForm()));
        this.images.put("card", new Image(getClass().getResource("/com/bold/cincuentazo/images/card.png").toExternalForm()));
    }

    private Image returnImageByStick(String suit){
        return this.images.get(suit);
    }

    private void updateUIPointOnTable(){
        this.labelPointOnTable.setText(String.valueOf(this.table.getPointOnTable()));
    }

    /**
     * Method put a card on table and update values of table (point on table, UI of card on table)
     * @param card
     */
    private void putCardOnTable(Card card){
        Integer value = returnFinalValueOfCards(card, table.getPointOnTable());
        if (value == null) return;
        this.table.setPointOnTable(table.getPointOnTable() + ("A".equals(card.getValue()) ? value : getValueOfCard(card.getValue())));

        this.updateCardOnTableAndUI(card);
        this.updateUIPointOnTable();
    }

    /**
     * Method to update card on table class and table ui
     * @param card
     */
    private void updateCardOnTableAndUI(Card card){
        this.table.setCardOnTable(card);
        this.labelCardTable.setText(card.getValue());
        this.imageCardTable.setImage(returnImageByStick(card.getSuit()));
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

    private Integer returnFinalValueOfCards(Card card, int point){
        // if card is "A"
        if ("A".equals(card.getValue())){
            if (point + 10 <= 50){
                return 10;
            }
            if (point + 1 <= 50){
                return 1;
            }
            return null;
        }
        // another cards
        Integer value = getValueOfCard(card.getValue());
        if (point + value <= 50) {
            return value;
        }
        return null;
    }

    private Integer getPlayDeltaForCard(Card card, int current){
        String v = card.getValue();
        if ("A".equals(v)){
            if (current + 10 <= 50) return 10;
            if (current + 1 <= 50) return 1;
            return null;
        }
        Integer base = getValueOfCard(v);
        if (current + base <= 50) return base;
        return null;
    }

    private void refreshUserHandView(){
        Deck hand = players.get(0).getCardsPlayer();
        List<Card> list = new ArrayList<>(hand.getAll());
        renderCardInLabel(labelHandOne, this.imageCardHandOne, list.size() > 0 ? list.get(0) : null);
        renderCardInLabel(labelHandTwo, this.imageCardHandTwo, list.size() > 1 ? list.get(1) : null);
        renderCardInLabel(labelHandThree, this.imageCardHandThree, list.size() > 2 ? list.get(2) : null);
        renderCardInLabel(labelHandFour, this.imageCardHandFour, list.size() > 3 ? list.get(3) : null);
    }

    private void renderCardInLabel(Label label, ImageView image, Card card){
        if(card == null){
            label.setText("");
            image.setImage(null);
            label.setDisable(true);
            return;
        }
        label.setText(card.getValue());
        image.setImage(returnImageByStick(card.getSuit()));
        label.setDisable(false);
    }

    private void onHumanCardSelected(int pos){
        // ignore clicks if not human turn
        if (playerGame != 0) return;
        Player player   = players.get(0);
        Deck hand       = player.getCardsPlayer();
        if (hand.getAll().size() <= pos) return;
        Card card       = hand.get(pos);

        hand.printCards();

        // validate card if this is "A"
        Integer value = returnFinalValueOfCards(card, table.getPointOnTable());
        if (value == null){
            return;
        }
        player.launchCard(card);

        this.putCardOnTable(card);
        drawOneCardForPlayer(0);
        refreshUserHandView();
        nextTurn();
    }

    /**
     * Method for giving card to player
     */
    private void drawOneCardForPlayer(int idx){
        if (table.getCards().size() > 0){
            players.get(idx).takeACard(table.getCards().removeTopCard());
        }
    }

    /**
     * Method for update turn label
     */
    private void updateTurnLabel(){
        Player p = players.get(playerGame);
        labelPlayerGame.setText(p.getName());
    }

    private void nextTurn(){
        int total = players.size();
        do {
            playerGame = (playerGame + 1) % total;
        } while (eliminated.contains(playerGame));
        updateTurnLabel();
        updatePlayableForHuman();
        computerPlayerTurn();
    }

    private void updatePlayableForHuman(){
        boolean humanTurn = playerGame == 0;
        Label[] labels = new Label[]{labelHandOne, labelHandTwo, labelHandThree, labelHandFour};
        if (!humanTurn){
            for (Label l : labels) l.setDisable(true);
            return;
        }
        Deck hand = players.get(0).getCardsPlayer();
        for (int i = 0; i < labels.length; i++){
            if (hand.size() <= i){
                labels[i].setDisable(true);
            } else {
                Card c = hand.get(i);
                labels[i].setDisable(getPlayDeltaForCard(c, table.getPointOnTable()) == null);
            }
        }
        // validate if human player has any playable card
        if (!playerHasAnyPlayableCard(0)){
            deletePlayer(0);
            checkGameOverOrAdvanceGame();
        }
    }

    private boolean playerHasAnyPlayableCard(int idx){
        Deck hand = players.get(idx).getCardsPlayer();
        for (Card card : hand.getAll()){
            if (returnFinalValueOfCards(card, table.getPointOnTable()) != null) return true;
        }
        return false;
    }

    private void computerPlayerTurn(){
        // not is turn for computer player
        if(playerGame == 0) return;
        // if player is delete, run nextTurn
        if (eliminated.contains(playerGame)){
            nextTurn();
            return;
        }
        // Run thread for computer player turn
        TaskController taskController = new TaskController();
        taskController.startTask(() -> {
            try{
                // computer player can't play
                if(!playerHasAnyPlayableCard(playerGame)){
                    Platform.runLater(()->{
                        deletePlayer(playerGame);
                        checkGameOverOrAdvanceGame();
                    });
                    return;
                }
                // computer player can play
                Player player = players.get(playerGame);

                System.out.println("Turno de jugador computadora " + player.getName());

                Deck hand = player.getCardsPlayer();
                List<Integer> playableIdx = new ArrayList<>();
                for (int i = 0; i < hand.size(); i++){
                    if( returnFinalValueOfCards(hand.get(i), table.getPointOnTable()) != null){
                        playableIdx.add(i);
                    }
                }
                hand.printCards();

                // if computer player hasn't playable cards, then delete player
                if (playableIdx.isEmpty()){
                    Platform.runLater(() -> {
                        deletePlayer(playerGame);
                        checkGameOverOrAdvanceGame();
                    });
                    return;
                }
                // get random card for play
                int choose = playableIdx.get(random.nextInt(playableIdx.size()));
                Card cardSelected = hand.get(choose);
                Integer value = returnFinalValueOfCards(cardSelected, table.getPointOnTable());
                Platform.runLater(() -> {
                    players.get(playerGame).launchCard(cardSelected);
                    putCardOnTable(cardSelected);
                    updateUIPointOnTable();
                    drawOneCardForPlayer(playerGame);
                    System.out.println("NEXT TURN");
                    nextTurn();
                });
            }catch(Exception e){
                e.printStackTrace();
            }
        }, 2000 + random.nextInt(2001));
    }

    private void deletePlayer(int idx){
        Player player = players.get(idx);
        System.out.println("Jugador eliminado: " + player.getName());
        Deck hand = player.getCardsPlayer();
        for (Card c : hand.getAll()){
            table.getCards().addCardDown(c);
        }
        player.setCardsPlayer(new Deck());
        eliminated.add(idx);
        updateUIPlayerDelete();
    }

    private void updateUIPlayerDelete(){
        for (Integer i : eliminated){
            switch (i){
                case 1:
                    computer1.setTextFill(Color.rgb(255,0,0));
                    cardsComputer1.setOpacity(0.5);
                break;
                case 2:
                    computer2.setTextFill(Color.rgb(255,0,0));
                    cardsComputer2.setOpacity(0.5);
                break;
                case 3:
                    computer3.setTextFill(Color.rgb(255,0,0));
                    cardsComputer3.setOpacity(0.5);
                break;
            }
        }
    }

    private void checkGameOverOrAdvanceGame(){
        int alives = players.size() - eliminated.size();
        if (alives == 1){
            for (int i = 0; i < players.size(); i++){
                if (!eliminated.contains(i)){
                    labelPlayerGame.setText("Ganador: " + players.get(i).getName());
                    labelPlayerGame.setTextFill(new Color(0.3725, 0.8667, 0.0392, 1.0));
                    labelHandOne.setDisable(true);
                    labelHandTwo.setDisable(true);
                    labelHandThree.setDisable(true);
                    labelHandFour.setDisable(true);
                    return;
                }
            }
        } else {
            nextTurn();
        }
    }

}
