package com.bold.cincuentazo.navigation;

import com.bold.cincuentazo.views.GameView;
import com.bold.cincuentazo.views.MenuView;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class NavigationManager implements INavigationManager{
    private static NavigationManager instance;
    private final Stage mainStage;

    public NavigationManager(Stage mainStage){
        this.mainStage = mainStage;
    }

    public static NavigationManager getInstance(Stage mainStage){
        if(instance == null){
            return instance = new NavigationManager(mainStage);
        }
        return instance;
    }

    @Override
    public void showMenu() throws IOException {
        MenuView view = new MenuView();
        Scene scene = new Scene(view.getView());
        this.mainStage.setScene(scene);
        this.mainStage.show();
    }

    @Override
    public void showGame() throws IOException{
        GameView view = new GameView();
        this.mainStage.getScene().setRoot(view.getView());
        this.mainStage.setHeight(500);
        this.mainStage.setWidth(600);
        this.mainStage.show();
    }


}
