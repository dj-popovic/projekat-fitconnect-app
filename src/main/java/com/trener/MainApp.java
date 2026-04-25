package com.trener;

import com.trener.view.LoginView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MainApp extends Application {

    public static Stage primaryStage;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;

        // Učitaj fontove
        Font.loadFont(getClass().getResourceAsStream("/fonts/Inter-Regular.ttf"), 14);
        Font.loadFont(getClass().getResourceAsStream("/fonts/Inter-Bold.ttf"), 14);
        Font.loadFont(getClass().getResourceAsStream("/fonts/Poppins-Regular.ttf"), 14);
        Font.loadFont(getClass().getResourceAsStream("/fonts/Poppins-Bold.ttf"), 14);

        stage.setTitle("FitConnect — Online Personalni Trener");
        stage.setMinWidth(1100);
        stage.setMinHeight(700);

        showLogin();
        stage.show();
    }

    public static void showLogin() {
        LoginView loginView = new LoginView();
        Scene scene = new Scene(loginView.getRoot(), 1200, 760);
        scene.getStylesheets().add(MainApp.class.getResource("/styles.css").toExternalForm());
        primaryStage.setScene(scene);
    }

    public static void setScene(javafx.scene.Parent root) {
        Scene scene = new Scene(root, 1200, 750);
        scene.getStylesheets().add(MainApp.class.getResource("/styles.css").toExternalForm());
        primaryStage.setScene(scene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
