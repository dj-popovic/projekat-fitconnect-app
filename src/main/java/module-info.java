module com.trener {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;

    opens com.trener to javafx.fxml;
    opens com.trener.model to javafx.base;
    opens com.trener.view to javafx.fxml;
    opens com.trener.view.admin to javafx.fxml;
    opens com.trener.view.trener to javafx.fxml;
    opens com.trener.view.klijent to javafx.fxml;
    //opens com.trener.controller to javafx.fxml;

    exports com.trener;
    exports com.trener.model;
    exports com.trener.model.enums;
    exports com.trener.service;
    exports com.trener.repository;
    exports com.trener.view;
    exports com.trener.view.admin;
    exports com.trener.view.trener;
    exports com.trener.view.klijent;
}
