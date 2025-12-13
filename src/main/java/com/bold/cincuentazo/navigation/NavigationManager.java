package com.bold.cincuentazo.navigation;

import com.bold.cincuentazo.exceptions.ViewLoadException;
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
    public void showMenu() throws ViewLoadException {
        try {
            MenuView view = new MenuView();
            Scene scene = new Scene(view.getView());
            this.mainStage.setScene(scene);
            this.mainStage.show();
        } catch (IOException e) {
            throw new ViewLoadException("No se pudo cargar la vista del menú", e);
        }
    }

    @Override
    public void showGame() throws ViewLoadException{
        try {
            GameView view = new GameView();
            this.mainStage.getScene().setRoot(view.getView());
            this.mainStage.setHeight(600);
            this.mainStage.setWidth(750);
            this.mainStage.show();
        } catch (IOException e) {
            throw new ViewLoadException("No se pudo cargar la vista del juego", e);
        }
    }

}
