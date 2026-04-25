package com.trener.view.admin;

import com.trener.MainApp;
import com.trener.model.*;
import com.trener.repository.DataStore;
import com.trener.service.AdminService;
import com.trener.service.KorisnikService;
import com.trener.view.ViewUtils;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

public class AdminDashboard {

    private final DataStore store = DataStore.getInstance();
    private final AdminService adminService = new AdminService();
    private BorderPane root;
    private StackPane contentArea;
    private Button activeNavBtn;

    public AdminDashboard() { buildUI(); }
    public BorderPane getRoot() { return root; }

    private void buildUI() {
        root = new BorderPane();
        root.setStyle("-fx-background-color:#1A2744;");
        root.setLeft(buildSidebar());
        contentArea = new StackPane();
        contentArea.setStyle("-fx-background-color:#1A2744;");
        root.setCenter(contentArea);
        showPage("dashboard");
    }

    private VBox buildSidebar() {
        VBox sidebar = new VBox(8);
        sidebar.getStyleClass().add("sidebar");
        sidebar.setPadding(new Insets(24, 16, 24, 16));

        Label logo = new Label("FitConnect");
        logo.setStyle("-fx-font-family:'Poppins';-fx-font-size:18px;-fx-font-weight:bold;" +
                "-fx-text-fill:#22C55E;-fx-padding:0 0 16 0;");

        Label roleLabel = new Label("ADMIN PANEL");
        roleLabel.setStyle("-fx-text-fill:#64748B;-fx-font-size:10px;" +
                "-fx-font-weight:bold;-fx-padding:0 0 8 4;-fx-font-family:'Inter';");

        // Unicode ikone — rade bez kvadratica na svim OS
        String[][] navItems = {
            {"\uD83C\uDFE0", "Dashboard",  "dashboard"},
            {"\uD83C\uDFCB", "Sprave",     "sprave"},
            {"\uD83C\uDF92", "Rekviziti",  "rekviziti"},
            {"\uD83D\uDC65", "Treneri",    "treneri"},
            {"\uD83D\uDCCA", "Izvestaji",  "izvestaji"}
        };
        VBox navBox = new VBox(4);
        for (String[] item : navItems) {
            // Emoji u Label-u bez font-family, tekst u drugom Label-u sa Inter fontom
            Label iconLbl = new Label(item[0]);
            iconLbl.setStyle("-fx-font-size:14px;");
            Label textLbl = new Label(item[1]);
            textLbl.setStyle("-fx-font-family:'Inter'; -fx-font-size:13px;");
            HBox btnBox = new HBox(10, iconLbl, textLbl);
            btnBox.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
            Button btn = new Button();
            btn.setGraphic(btnBox);
            btn.getStyleClass().add("nav-item");
            btn.setOnAction(e -> { setActiveNav(btn); showPage(item[2]); });
            navBox.getChildren().add(btn);
            if (item[2].equals("dashboard")) setActiveNav(btn);
        }

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button logoutBtn = new Button("✖  Odjava");
        logoutBtn.getStyleClass().add("nav-item");
        logoutBtn.setOnAction(e -> { new KorisnikService().odjava(); MainApp.showLogin(); });

        sidebar.getChildren().addAll(logo, roleLabel, navBox, spacer, logoutBtn);
        return sidebar;
    }

    private void setActiveNav(Button btn) {
        if (activeNavBtn != null) activeNavBtn.getStyleClass().remove("nav-item-active");
        btn.getStyleClass().add("nav-item-active");
        activeNavBtn = btn;
    }

    private void showPage(String page) {
        contentArea.getChildren().clear();
        switch (page) {
            case "dashboard" -> contentArea.getChildren().add(buildDashboardPage());
            case "sprave"    -> contentArea.getChildren().add(buildSpravePage());
            case "rekviziti" -> contentArea.getChildren().add(buildRekvizitPage());
            case "treneri"   -> contentArea.getChildren().add(buildTreneriPage());
            case "izvestaji" -> contentArea.getChildren().add(buildIzvestajiPage());
        }
    }

    // ── DASHBOARD ────────────────────────────────────────────────────────────
    private ScrollPane buildDashboardPage() {
        VBox page = new VBox(24);
        page.setPadding(new Insets(32));

        Label title = ViewUtils.titleLabel("Dashboard");
        Label sub   = ViewUtils.mutedLabel("Pregled sistema");

        HBox stats = new HBox(16);
        stats.getChildren().addAll(
            ViewUtils.statCard(String.valueOf(store.getTreneri().size()),   "Trenera"),
            ViewUtils.statCard(String.valueOf(store.getKlijenti().size()),  "Klijenata"),
            ViewUtils.statCard(String.valueOf(store.getSprave().size()),    "Sprava"),
            ViewUtils.statCard(String.valueOf(store.getRekviziti().size()), "Rekvizita")
        );

        Label topTitle = ViewUtils.sectionLabel("TOP TRENERI PO OCENI");
        VBox treneriList = new VBox(8);
        int rank = 1;
        for (Trener t : adminService.getTreneriSortiraniPoOceni()) {
            HBox row = new HBox(14);
            row.setAlignment(Pos.CENTER_LEFT);
            row.getStyleClass().add("card");
            row.setPadding(new Insets(14, 20, 14, 20));

            Label rankLbl = new Label("#" + rank++);
            rankLbl.setStyle("-fx-font-family:'Poppins';-fx-font-size:18px;" +
                    "-fx-font-weight:bold;-fx-text-fill:#22C55E;-fx-min-width:36px;");
            VBox info = new VBox(3);
            Label nameLbl = new Label(t.getPunoIme());
            nameLbl.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;" +
                    "-fx-text-fill:#F1F5F9;-fx-font-size:14px;");
            Label specLbl = ViewUtils.mutedLabel(t.getSpecijalnost() + " · " + t.getKlijenti().size() + " klijenata");
            info.getChildren().addAll(nameLbl, specLbl);

            Region sp = ViewUtils.spacer();
            String ocStr = t.getProsecnaOcena() > 0
                    ? "★ " + String.format("%.1f", t.getProsecnaOcena()).replace(".", ",") : "Bez ocene";
            Label ocLbl = new Label(ocStr);
            ocLbl.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#FDE047;");

            row.getChildren().addAll(rankLbl, info, sp, ocLbl);
            treneriList.getChildren().add(row);
        }

        page.getChildren().addAll(title, sub, stats, topTitle, treneriList);
        return scrollWrap(page);
    }

    // ── SPRAVE (CRUD) ─────────────────────────────────────────────────────────
    private ScrollPane buildSpravePage() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(32));

        Label title = ViewUtils.titleLabel("Sprave za vezbanje");

        // Add row
        HBox addRow = new HBox(12);
        addRow.setAlignment(Pos.CENTER_LEFT);
        TextField nazF = ViewUtils.styledTextField("Naziv sprave...");
        HBox.setHgrow(nazF, Priority.ALWAYS);
        Button addBtn = ViewUtils.primaryButton("+ Dodaj spravu");
        addBtn.setMaxWidth(Region.USE_PREF_SIZE);
        addRow.getChildren().addAll(nazF, addBtn);
        Label errLbl = ViewUtils.errorLabel();

        // Table
        TableView<Sprava> table = buildSpravaTable();
        table.setItems(FXCollections.observableArrayList(store.getSprave()));
        VBox.setVgrow(table, Priority.ALWAYS);
        table.setPrefHeight(420);

        addBtn.setOnAction(e -> {
            errLbl.setText("");
            try {
                adminService.dodajSpravu(nazF.getText().trim());
                table.setItems(FXCollections.observableArrayList(store.getSprave()));
                nazF.clear();
            } catch (Exception ex) { errLbl.setText(ex.getMessage()); }
        });

        page.getChildren().addAll(title, addRow, errLbl, table);
        return scrollWrap(page);
    }

    private TableView<Sprava> buildSpravaTable() {
        TableView<Sprava> table = new TableView<>();

        TableColumn<Sprava, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(60); idCol.setMinWidth(60); idCol.setMaxWidth(60);

        TableColumn<Sprava, String> nazCol = new TableColumn<>("Naziv sprave");
        nazCol.setCellValueFactory(new PropertyValueFactory<>("naziv"));
        nazCol.setPrefWidth(340);

        TableColumn<Sprava, Void> actCol = new TableColumn<>("Akcije");
        actCol.setPrefWidth(220); actCol.setMinWidth(220);
        actCol.setCellFactory(col -> new TableCell<>() {
            private final Button editBtn = new Button("Izmeni");
            private final Button delBtn  = new Button("Obrisi");
            private final HBox box = new HBox(8, editBtn, delBtn);
            {
                editBtn.getStyleClass().add("btn-secondary");
                delBtn.getStyleClass().add("btn-danger");
                box.setAlignment(Pos.CENTER_LEFT);
                box.setPadding(new Insets(4, 0, 4, 0));
                editBtn.setOnAction(e -> {
                    Sprava s = getTableView().getItems().get(getIndex());
                    TextInputDialog d = new TextInputDialog(s.getNaziv());
                    d.setTitle("Izmeni spravu"); d.setHeaderText(null);
                    d.setContentText("Novi naziv:");
                    d.showAndWait().ifPresent(n -> { if (!n.isBlank()) { adminService.izmeniSpravu(s, n); getTableView().refresh(); } });
                });
                delBtn.setOnAction(e -> {
                    Sprava s = getTableView().getItems().get(getIndex());
                    if (ViewUtils.showConfirm("Brisanje", "Obrisati '" + s.getNaziv() + "'?")) {
                        adminService.obrisiSpravu(s);
                        getTableView().setItems(FXCollections.observableArrayList(store.getSprave()));
                    }
                });
            }
            @Override protected void updateItem(Void v, boolean empty) {
                super.updateItem(v, empty);
                setGraphic(empty ? null : box);
            }
        });

        table.getColumns().addAll(idCol, nazCol, actCol);
        return table;
    }

    // ── REKVIZITI (CRUD) ──────────────────────────────────────────────────────
    private ScrollPane buildRekvizitPage() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(32));

        Label title = ViewUtils.titleLabel("Rekviziti");

        HBox addRow = new HBox(12);
        addRow.setAlignment(Pos.CENTER_LEFT);
        TextField nazF = ViewUtils.styledTextField("Naziv rekvizita...");
        HBox.setHgrow(nazF, Priority.ALWAYS);
        Button addBtn = ViewUtils.primaryButton("+ Dodaj rekvizit");
        addBtn.setMaxWidth(Region.USE_PREF_SIZE);
        addRow.getChildren().addAll(nazF, addBtn);
        Label errLbl = ViewUtils.errorLabel();

        TableView<Rekvizit> table = buildRekvizitTable();
        table.setItems(FXCollections.observableArrayList(store.getRekviziti()));
        table.setPrefHeight(420);
        VBox.setVgrow(table, Priority.ALWAYS);

        addBtn.setOnAction(e -> {
            errLbl.setText("");
            try {
                adminService.dodajRekvizit(nazF.getText().trim());
                table.setItems(FXCollections.observableArrayList(store.getRekviziti()));
                nazF.clear();
            } catch (Exception ex) { errLbl.setText(ex.getMessage()); }
        });

        page.getChildren().addAll(title, addRow, errLbl, table);
        return scrollWrap(page);
    }

    private TableView<Rekvizit> buildRekvizitTable() {
        TableView<Rekvizit> table = new TableView<>();

        TableColumn<Rekvizit, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(60); idCol.setMinWidth(60); idCol.setMaxWidth(60);

        TableColumn<Rekvizit, String> nazCol = new TableColumn<>("Naziv rekvizita");
        nazCol.setCellValueFactory(new PropertyValueFactory<>("naziv"));
        nazCol.setPrefWidth(340);

        TableColumn<Rekvizit, Void> actCol = new TableColumn<>("Akcije");
        actCol.setPrefWidth(220); actCol.setMinWidth(220);
        actCol.setCellFactory(col -> new TableCell<>() {
            private final Button editBtn = new Button("Izmeni");
            private final Button delBtn  = new Button("Obrisi");
            private final HBox box = new HBox(8, editBtn, delBtn);
            {
                editBtn.getStyleClass().add("btn-secondary");
                delBtn.getStyleClass().add("btn-danger");
                box.setAlignment(Pos.CENTER_LEFT);
                box.setPadding(new Insets(4, 0, 4, 0));
                editBtn.setOnAction(e -> {
                    Rekvizit r = getTableView().getItems().get(getIndex());
                    TextInputDialog d = new TextInputDialog(r.getNaziv());
                    d.setTitle("Izmeni rekvizit"); d.setHeaderText(null);
                    d.setContentText("Novi naziv:");
                    d.showAndWait().ifPresent(n -> { if (!n.isBlank()) { adminService.izmeniRekvizit(r, n); getTableView().refresh(); } });
                });
                delBtn.setOnAction(e -> {
                    Rekvizit r = getTableView().getItems().get(getIndex());
                    if (ViewUtils.showConfirm("Brisanje", "Obrisati '" + r.getNaziv() + "'?")) {
                        adminService.obrisiRekvizit(r);
                        getTableView().setItems(FXCollections.observableArrayList(store.getRekviziti()));
                    }
                });
            }
            @Override protected void updateItem(Void v, boolean empty) {
                super.updateItem(v, empty);
                setGraphic(empty ? null : box);
            }
        });

        table.getColumns().addAll(idCol, nazCol, actCol);
        return table;
    }

    // ── TRENERI ───────────────────────────────────────────────────────────────
    private ScrollPane buildTreneriPage() {
        VBox page = new VBox(24);
        page.setPadding(new Insets(32));

        Label title = ViewUtils.titleLabel("Treneri — sortirani po oceni");

        // Registracija forma
        VBox regCard = ViewUtils.card();
        Label regTitle = ViewUtils.sectionLabel("REGISTRUJ NOVOG TRENERA");

        HBox row1 = new HBox(12);
        TextField imeF   = ViewUtils.styledTextField("Ime");
        TextField prezF  = ViewUtils.styledTextField("Prezime");
        TextField userF  = ViewUtils.styledTextField("Korisnicko ime");
        HBox.setHgrow(imeF, Priority.ALWAYS);
        HBox.setHgrow(prezF, Priority.ALWAYS);
        HBox.setHgrow(userF, Priority.ALWAYS);
        row1.getChildren().addAll(imeF, prezF, userF);

        HBox row2 = new HBox(12);
        PasswordField passF = new PasswordField();
        passF.setPromptText("Lozinka");
        TextField specF = ViewUtils.styledTextField("Specijalnost");
        DatePicker dateP = new DatePicker();
        dateP.setPromptText("Datum rodjenja");
        HBox.setHgrow(passF, Priority.ALWAYS);
        HBox.setHgrow(specF, Priority.ALWAYS);
        HBox.setHgrow(dateP, Priority.ALWAYS);
        row2.getChildren().addAll(passF, specF, dateP);

        ComboBox<com.trener.model.enums.Pol> polCombo = new ComboBox<>();
        polCombo.getItems().addAll(com.trener.model.enums.Pol.values());
        polCombo.setPromptText("Pol");
        polCombo.setMaxWidth(200);

        TextArea bioArea = ViewUtils.styledTextArea("Biografija trenera...");
        bioArea.setPrefRowCount(2);
        bioArea.setMaxWidth(Double.MAX_VALUE);

        Label errLbl = ViewUtils.errorLabel();
        Button regBtn = ViewUtils.primaryButton("Registruj trenera");
        regBtn.setMaxWidth(Region.USE_PREF_SIZE);

        regCard.getChildren().addAll(regTitle, row1, row2, polCombo, bioArea, errLbl, regBtn);

        // Lista trenera
        Label listTitle = ViewUtils.sectionLabel("LISTA TRENERA");
        VBox listBox = new VBox(10);
        refreshTreneriList(listBox);

        regBtn.setOnAction(e -> {
            errLbl.setText("");
            try {
                new KorisnikService().registrujTrenera(
                        userF.getText().trim(), passF.getText(),
                        imeF.getText().trim(), prezF.getText().trim(),
                        dateP.getValue(), polCombo.getValue(),
                        specF.getText().trim(), bioArea.getText().trim());
                ViewUtils.showAlert("Uspesno!", "Trener je registrovan.", Alert.AlertType.INFORMATION);
                imeF.clear(); prezF.clear(); userF.clear(); passF.clear();
                specF.clear(); bioArea.clear(); polCombo.setValue(null);
                refreshTreneriList(listBox);
            } catch (Exception ex) { errLbl.setText(ex.getMessage()); }
        });

        page.getChildren().addAll(title, regCard, listTitle, listBox);
        return scrollWrap(page);
    }

    private void refreshTreneriList(VBox container) {
        container.getChildren().clear();
        int rank = 1;
        for (Trener t : adminService.getTreneriSortiraniPoOceni()) {
            HBox row = new HBox(16);
            row.setAlignment(Pos.CENTER_LEFT);
            row.getStyleClass().add("card");
            row.setPadding(new Insets(14, 20, 14, 20));

            Label rankLbl = new Label("#" + rank++);
            rankLbl.setStyle("-fx-font-family:'Poppins';-fx-font-size:20px;" +
                    "-fx-font-weight:bold;-fx-text-fill:#22C55E;-fx-min-width:42px;");
            VBox info = new VBox(4);
            Label nameLbl = new Label(t.getPunoIme());
            nameLbl.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;" +
                    "-fx-text-fill:#F1F5F9;-fx-font-size:14px;");
            Label specLbl = ViewUtils.mutedLabel(t.getSpecijalnost() + " · @" + t.getKorisnickoIme());
            info.getChildren().addAll(nameLbl, specLbl);

            Region sp = ViewUtils.spacer();
            String ocStr = t.getProsecnaOcena() > 0
                    ? "★ " + String.format("%.1f", t.getProsecnaOcena()).replace(".", ",") : "—";
            Label ocLbl = new Label(ocStr);
            ocLbl.setStyle("-fx-font-size:18px;-fx-font-weight:bold;-fx-text-fill:#FDE047;");
            Label kLbl = ViewUtils.mutedLabel(t.getKlijenti().size() + " klijenata");

            VBox scoreBox = new VBox(2); scoreBox.setAlignment(Pos.CENTER_RIGHT);
            scoreBox.getChildren().addAll(ocLbl, kLbl);

            row.getChildren().addAll(rankLbl, info, sp, scoreBox);
            container.getChildren().add(row);
        }
    }

    // ── IZVESTAJI ─────────────────────────────────────────────────────────────
    private ScrollPane buildIzvestajiPage() {
        VBox page = new VBox(24);
        page.setPadding(new Insets(32));

        Label title = ViewUtils.titleLabel("Finansijski izvestaji");

        VBox formCard = ViewUtils.card();
        Label formTitle = ViewUtils.sectionLabel("GENERIŠI IZVESTAJ");

        ComboBox<String> tipCombo = new ComboBox<>();
        tipCombo.getItems().addAll("Mesecni", "Kvartalni", "Godisnji");
        tipCombo.setPromptText("Tip izvestaja");
        tipCombo.setMaxWidth(Double.MAX_VALUE);

        TextField periodF = ViewUtils.styledTextField("Period (npr. Januar 2025, Q1 2025)");
        periodF.setMaxWidth(Double.MAX_VALUE);
        TextField zaradaF = ViewUtils.styledTextField("Ukupna zarada (RSD)");
        zaradaF.setMaxWidth(Double.MAX_VALUE);

        Label errLbl = ViewUtils.errorLabel();
        Button genBtn = ViewUtils.primaryButton("Generisi izvestaj");
        genBtn.setMaxWidth(Region.USE_PREF_SIZE);

        formCard.getChildren().addAll(formTitle, tipCombo, periodF, zaradaF, errLbl, genBtn);

        Label listTitle = ViewUtils.sectionLabel("GENERISANI IZVESTAJI");
        VBox listBox = new VBox(8);
        refreshIzvestajiList(listBox);

        genBtn.setOnAction(e -> {
            errLbl.setText("");
            try {
                String tip    = tipCombo.getValue();
                String period = periodF.getText().trim();
                double zarada = Double.parseDouble(zaradaF.getText().trim());
                if (tip == null || period.isEmpty()) { errLbl.setText("Popuni sva polja!"); return; }
                adminService.generisiIzvestaj(tip, period, zarada);
                periodF.clear(); zaradaF.clear(); tipCombo.setValue(null);
                refreshIzvestajiList(listBox);
            } catch (NumberFormatException ex) { errLbl.setText("Unesi ispravnu vrednost zarade!"); }
        });

        page.getChildren().addAll(title, formCard, listTitle, listBox);
        return scrollWrap(page);
    }

    private void refreshIzvestajiList(VBox container) {
        container.getChildren().clear();
        for (Izvestaj iz : store.getIzvestaji()) {
            HBox row = new HBox(16);
            row.setAlignment(Pos.CENTER_LEFT);
            row.getStyleClass().add("card");
            row.setPadding(new Insets(12, 20, 12, 20));

            Label tipLbl = ViewUtils.statusBadge(iz.getTip(), "blue");
            Label perLbl = new Label(iz.getPeriod());
            perLbl.setStyle("-fx-font-family:'Inter';-fx-text-fill:#E2E8F0;-fx-font-size:13px;");
            Region sp = ViewUtils.spacer();
            Label zarLbl = new Label(String.format("%.2f RSD", iz.getUkupnaZarada()));
            zarLbl.setStyle("-fx-font-family:'Poppins';-fx-font-weight:bold;" +
                    "-fx-text-fill:#4ADE80;-fx-font-size:15px;");

            row.getChildren().addAll(tipLbl, perLbl, sp, zarLbl);
            container.getChildren().add(row);
        }
        if (store.getIzvestaji().isEmpty())
            container.getChildren().add(ViewUtils.mutedLabel("Nema generisanih izvestaja."));
    }

    private ScrollPane scrollWrap(VBox page) {
        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color:transparent;-fx-border-color:transparent;");
        return scroll;
    }
}
