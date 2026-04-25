package com.trener.view;

import com.trener.MainApp;
import com.trener.model.Admin;
import com.trener.model.Klijent;
import com.trener.model.Trener;
import com.trener.model.enums.Pol;
import com.trener.model.enums.TipVezbanja;
import com.trener.service.KorisnikService;
import com.trener.view.admin.AdminDashboard;
import com.trener.view.klijent.KlijentDashboard;
import com.trener.view.trener.TrenerDashboard;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.time.LocalDate;

public class LoginView {

    private final KorisnikService korisnikService = new KorisnikService();
    private BorderPane root;

    public LoginView() { buildUI(); }
    public BorderPane getRoot() { return root; }

    private void buildUI() {
        root = new BorderPane();
        root.setStyle("-fx-background-color: #1A2744;");
        showLogin();
    }

    private VBox buildLeftPanel() {
        VBox panel = new VBox(24);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(60, 40, 60, 40));
        panel.setStyle("-fx-background-color: #152038;");
        panel.setPrefWidth(420);
        panel.setMinWidth(420);
        panel.setMaxWidth(420);

        Label logo = new Label("💪");
        logo.setStyle("-fx-font-size:56px; -fx-text-fill:#22C55E;"
                + " -fx-background-color:#213060;"
                + " -fx-background-radius:16px; -fx-padding:16 24 16 24;");

        Label appName = new Label("FitConnect");
        appName.setStyle("-fx-font-family:'Poppins'; -fx-font-size:36px;"
                + " -fx-font-weight:bold; -fx-text-fill:#22C55E;");

        Label tagline = new Label("Tvoj personalni trener,\ngde god da si.");
        tagline.setStyle("-fx-font-family:'Inter'; -fx-font-size:15px;"
                + " -fx-text-fill:#64748B; -fx-text-alignment:center;");
        tagline.setAlignment(Pos.CENTER);

        Separator sep = new Separator();

        VBox features = new VBox(14);
        features.setAlignment(Pos.CENTER_LEFT);
        String[][] feats = {
            {"✅", "Povezi se sa licenciranim trenerom"},
            {"📋", "Dobij personalizovane treninge"},
            {"💬", "Komuniciraj u realnom vremenu"},
            {"⭐", "Ocenjuj vezbe i napreduj"}
        };
        for (String[] f : feats) {
            HBox row = new HBox(12);
            row.setAlignment(Pos.CENTER_LEFT);
            Label icon = new Label(f[0]);
            icon.setStyle("-fx-font-size:16px;");
            Label txt = new Label(f[1]);
            txt.setStyle("-fx-font-family:'Inter'; -fx-font-size:13px; -fx-text-fill:#94A3B8;");
            row.getChildren().addAll(icon, txt);
            features.getChildren().add(row);
        }

        panel.getChildren().addAll(logo, appName, tagline, sep, features);
        return panel;
    }

    private void showLogin() {
        VBox leftPanel = buildLeftPanel();

        VBox form = new VBox(18);
        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(60, 72, 60, 72));
        form.setMaxWidth(460);

        Label title = ViewUtils.titleLabel("Dobrodosao nazad");
        Label subtitle = ViewUtils.mutedLabel("Uloguj se na svoj nalog");
        subtitle.setStyle("-fx-text-fill:#94A3B8; -fx-font-size:14px;");

        TextField usernameField = ViewUtils.styledTextField("Korisnicko ime");
        usernameField.setMaxWidth(Double.MAX_VALUE);
        PasswordField passwordField = ViewUtils.styledPasswordField("Lozinka");
        passwordField.setMaxWidth(Double.MAX_VALUE);

        Label errorLabel = ViewUtils.errorLabel();
        Button loginBtn = ViewUtils.primaryButton("Prijavi se");
        loginBtn.setMaxWidth(Double.MAX_VALUE);

        Separator sep = new Separator();
        Label noAccount = ViewUtils.mutedLabel("Nemas nalog?");
        Button registerBtn = new Button("Registruj se kao klijent");
        registerBtn.getStyleClass().add("btn-secondary");
        registerBtn.setMaxWidth(Double.MAX_VALUE);

        VBox demoBox = new VBox(6);
        demoBox.setStyle("-fx-background-color:#213060; -fx-background-radius:10px; -fx-padding:14;");
        Label demoTitle = new Label("Demo nalozi:");
        demoTitle.setStyle("-fx-font-family:'Inter'; -fx-font-size:11px;"
                + " -fx-font-weight:bold; -fx-text-fill:#22C55E;");
        demoBox.getChildren().add(demoTitle);
        String[][] demos = {
            {"Admin:", "admin / admin123"},
            {"Trener:", "marko.trener / lozinka1"},
            {"Klijent:", "petar.klijent / lozinka3"}
        };
        for (String[] d : demos) {
            HBox row = new HBox(8);
            Label k = new Label(d[0]);
            k.setStyle("-fx-font-size:11px; -fx-text-fill:#64748B; -fx-font-family:'Inter';");
            Label v = new Label(d[1]);
            v.setStyle("-fx-font-size:11px; -fx-text-fill:#94A3B8; -fx-font-family:'Inter';");
            row.getChildren().addAll(k, v);
            demoBox.getChildren().add(row);
        }

        loginBtn.setOnAction(e -> {
            errorLabel.setText("");
            String u = usernameField.getText().trim();
            String p = passwordField.getText();
            if (u.isEmpty() || p.isEmpty()) { errorLabel.setText("Popuni sva polja!"); return; }
            Object korisnik = korisnikService.prijava(u, p);
            if (korisnik == null) { errorLabel.setText("Pogresno korisnicko ime ili lozinka!"); return; }
            navigiraj(korisnik);
        });
        passwordField.setOnAction(e -> loginBtn.fire());
        registerBtn.setOnAction(e -> showRegister());

        form.getChildren().addAll(title, subtitle, usernameField, passwordField,
                errorLabel, loginBtn, sep, noAccount, registerBtn, demoBox);

        StackPane rightWrapper = new StackPane(form);
        rightWrapper.setStyle("-fx-background-color:#1A2744;");
        HBox layout = new HBox(leftPanel, rightWrapper);
        HBox.setHgrow(rightWrapper, Priority.ALWAYS);
        root.setCenter(layout);
    }

    private void showRegister() {
        VBox leftPanel = buildLeftPanel();

        TextField imeF     = ViewUtils.styledTextField("Ime");
        TextField prezimeF = ViewUtils.styledTextField("Prezime");
        TextField userF    = ViewUtils.styledTextField("Korisnicko ime");
        PasswordField passF = ViewUtils.styledPasswordField("Lozinka");

        HBox nameRow = new HBox(12, imeF, prezimeF);
        HBox.setHgrow(imeF, Priority.ALWAYS);
        HBox.setHgrow(prezimeF, Priority.ALWAYS);
        nameRow.setMaxWidth(Double.MAX_VALUE);

        DatePicker dateP = new DatePicker(LocalDate.of(2000, 1, 1));
        dateP.setMaxWidth(Double.MAX_VALUE);
        dateP.setPromptText("Datum rodjenja");

        ComboBox<Pol> polCombo = new ComboBox<>();
        polCombo.getItems().addAll(Pol.values());
        polCombo.setPromptText("Pol");
        polCombo.setMaxWidth(Double.MAX_VALUE);

        HBox datePolRow = new HBox(12, dateP, polCombo);
        HBox.setHgrow(dateP, Priority.ALWAYS);
        HBox.setHgrow(polCombo, Priority.ALWAYS);
        datePolRow.setMaxWidth(Double.MAX_VALUE);

        TextField visinaF = ViewUtils.styledTextField("Visina (cm)");
        TextField masaF   = ViewUtils.styledTextField("Masa (kg)");
        HBox bodyRow = new HBox(12, visinaF, masaF);
        HBox.setHgrow(visinaF, Priority.ALWAYS);
        HBox.setHgrow(masaF, Priority.ALWAYS);
        bodyRow.setMaxWidth(Double.MAX_VALUE);

        TextField obimiF   = ViewUtils.styledTextField("Obimi (npr. Grudi 100cm)");
        obimiF.setMaxWidth(Double.MAX_VALUE);
        TextArea zdravljeA = ViewUtils.styledTextArea("Zdravstveni problemi (opcionalno)");
        zdravljeA.setPrefRowCount(2);
        zdravljeA.setMaxWidth(Double.MAX_VALUE);

        ComboBox<TipVezbanja> tipCombo = new ComboBox<>();
        tipCombo.getItems().addAll(TipVezbanja.values());
        tipCombo.setPromptText("Tip vezbanja (Teretana / Kod kuce)");
        tipCombo.setMaxWidth(Double.MAX_VALUE);

        Label treninziLabel = new Label("Zeljeni broj treninga nedeljno:");
        treninziLabel.setStyle("-fx-text-fill:#94A3B8; -fx-font-size:12px; -fx-font-family:'Inter';");
        Spinner<Integer> treninziSpinner = new Spinner<>(1, 7, 3);
        treninziSpinner.setMaxWidth(Double.MAX_VALUE);

        Label errorLabel = ViewUtils.errorLabel();
        Button registerBtn = ViewUtils.primaryButton("Kreiraj nalog");
        registerBtn.setMaxWidth(Double.MAX_VALUE);
        Button backBtn = new Button("Nazad na prijavu");
        backBtn.getStyleClass().add("btn-secondary");
        backBtn.setMaxWidth(Double.MAX_VALUE);

        registerBtn.setOnAction(e -> {
            errorLabel.setText("");
            try {
                String ime     = imeF.getText().trim();
                String prezime = prezimeF.getText().trim();
                String user    = userF.getText().trim();
                String pass    = passF.getText();
                LocalDate datum = dateP.getValue();
                Pol pol        = polCombo.getValue();
                TipVezbanja tip = tipCombo.getValue();

                if (ime.isEmpty() || prezime.isEmpty() || user.isEmpty()
                        || pass.isEmpty() || datum == null || pol == null || tip == null) {
                    errorLabel.setText("Popuni sva obavezna polja!"); return;
                }
                double visina = visinaF.getText().isBlank() ? 0 : Double.parseDouble(visinaF.getText().trim());
                double masa   = masaF.getText().isBlank()   ? 0 : Double.parseDouble(masaF.getText().trim());

                korisnikService.registrujKlijenta(user, pass, ime, prezime, datum, pol,
                        visina, masa, obimiF.getText().trim(), zdravljeA.getText().trim(),
                        treninziSpinner.getValue(), tip);
                ViewUtils.showAlert("Uspesno!", "Nalog je kreiran! Dobrodosao, " + ime + "!", Alert.AlertType.INFORMATION);
                showLogin();
            } catch (NumberFormatException ex) {
                errorLabel.setText("Unesi ispravne vrednosti za visinu i masu!");
            } catch (Exception ex) {
                errorLabel.setText(ex.getMessage());
            }
        });
        backBtn.setOnAction(e -> showLogin());

        VBox form = new VBox(12);
        form.setPadding(new Insets(40, 60, 40, 60));
        form.setMaxWidth(520);

        Label title = ViewUtils.titleLabel("Kreiraj nalog");
        Label subtitle = ViewUtils.mutedLabel("Registracija klijenta");

        form.getChildren().addAll(title, subtitle,
                nameRow, userF, passF, datePolRow,
                bodyRow, obimiF, zdravljeA, tipCombo,
                treninziLabel, treninziSpinner,
                errorLabel, registerBtn, backBtn);

        ScrollPane scroll = new ScrollPane(form);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color:transparent; -fx-border-color:transparent;");

        StackPane rightWrapper = new StackPane(scroll);
        rightWrapper.setStyle("-fx-background-color:#1A2744;");
        HBox layout = new HBox(leftPanel, rightWrapper);
        HBox.setHgrow(rightWrapper, Priority.ALWAYS);
        root.setCenter(layout);
    }

    private void navigiraj(Object korisnik) {
        if (korisnik instanceof Admin)        MainApp.setScene(new AdminDashboard().getRoot());
        else if (korisnik instanceof Trener)  MainApp.setScene(new TrenerDashboard((Trener) korisnik).getRoot());
        else if (korisnik instanceof Klijent) MainApp.setScene(new KlijentDashboard((Klijent) korisnik).getRoot());
    }
}
