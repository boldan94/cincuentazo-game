module com.bold.cincuentazo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.bold.cincuentazo to javafx.fxml;
    exports com.bold.cincuentazo;
    exports com.bold.cincuentazo.views;
    opens com.bold.cincuentazo.controllers to javafx.fxml;
    opens com.bold.cincuentazo.views to javafx.fxml;
//    opens com.bold.cincuentazo.models to javafx.fxml;
}