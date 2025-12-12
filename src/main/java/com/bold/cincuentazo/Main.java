package com.bold.cincuentazo;

import com.bold.cincuentazo.navigation.INavigationManager;
import com.bold.cincuentazo.navigation.NavigationManager;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class Main extends Application {

    private static INavigationManager navigation;
    private static Stage mainStage;

    private static Integer oponents;

    public void start(Stage stage) throws IOException {
        mainStage = stage;
        navigation = new NavigationManager(stage);
        navigation.showMenu();
    }

    public static Stage getMainStage(){
        return mainStage;
    }

    public static INavigationManager getNavigation(){
        return navigation;
    }

    public static Integer getOponents(){
        return Main.oponents;
    }

    public static void setOponents(Integer oponents){
        Main.oponents = oponents;
    }
}
