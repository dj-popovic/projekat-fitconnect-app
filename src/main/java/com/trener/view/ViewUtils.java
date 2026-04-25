package com.trener.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class ViewUtils {

    public static Button primaryButton(String text) {
        Button btn = new Button(text);
        btn.getStyleClass().add("btn-primary");
        btn.setMaxWidth(Double.MAX_VALUE);
        return btn;
    }

    public static Button secondaryButton(String text) {
        Button btn = new Button(text);
        btn.getStyleClass().add("btn-secondary");
        return btn;
    }

    public static Button dangerButton(String text) {
        Button btn = new Button(text);
        btn.getStyleClass().add("btn-danger");
        return btn;
    }

    public static Label titleLabel(String text) {
        Label lbl = new Label(text);
        lbl.getStyleClass().add("title-label");
        return lbl;
    }

    public static Label subtitleLabel(String text) {
        Label lbl = new Label(text);
        lbl.getStyleClass().add("subtitle-label");
        return lbl;
    }

    public static Label sectionLabel(String text) {
        Label lbl = new Label(text);
        lbl.getStyleClass().add("section-label");
        return lbl;
    }

    public static Label mutedLabel(String text) {
        Label lbl = new Label(text);
        lbl.getStyleClass().add("muted-label");
        return lbl;
    }

    public static Label errorLabel() {
        Label lbl = new Label();
        lbl.getStyleClass().add("error-label");
        lbl.setWrapText(true);
        return lbl;
    }

    public static TextField styledTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        return tf;
    }

    public static PasswordField styledPasswordField(String prompt) {
        PasswordField pf = new PasswordField();
        pf.setPromptText(prompt);
        return pf;
    }

    public static TextArea styledTextArea(String prompt) {
        TextArea ta = new TextArea();
        ta.setPromptText(prompt);
        ta.setWrapText(true);
        return ta;
    }

    public static VBox card(javafx.scene.Node... children) {
        VBox box = new VBox(12);
        box.getStyleClass().add("card");
        box.getChildren().addAll(children);
        return box;
    }

    public static Region spacer() {
        Region r = new Region();
        HBox.setHgrow(r, Priority.ALWAYS);
        VBox.setVgrow(r, Priority.ALWAYS);
        return r;
    }

    public static Separator divider() {
        Separator sep = new Separator();
        sep.getStyleClass().add("divider");
        return sep;
    }

    public static Label statusBadge(String text, String type) {
        Label lbl = new Label(text);
        switch (type) {
            case "green" -> lbl.getStyleClass().add("badge-green");
            case "yellow" -> lbl.getStyleClass().add("badge-yellow");
            case "red" -> lbl.getStyleClass().add("badge-red");
            default -> lbl.getStyleClass().add("badge-blue");
        }
        return lbl;
    }

    public static void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        styleAlert(alert);
        alert.showAndWait();
    }

    public static boolean showConfirm(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        styleAlert(alert);
        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    private static void styleAlert(Alert alert) {
        DialogPane dp = alert.getDialogPane();
        dp.setStyle("-fx-background-color: #1E293B; -fx-font-family: 'Inter';");
        dp.lookup(".content.label").setStyle("-fx-text-fill: #F1F5F9;");
    }

    public static HBox statCard(String number, String description) {
        VBox content = new VBox(4);
        Label numLabel = new Label(number);
        numLabel.getStyleClass().add("stat-number");
        Label descLabel = new Label(description);
        descLabel.getStyleClass().add("stat-desc");
        content.getChildren().addAll(numLabel, descLabel);

        HBox card = new HBox(content);
        card.getStyleClass().add("stat-card");
        card.setPadding(new Insets(16, 20, 16, 20));
        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }
}
