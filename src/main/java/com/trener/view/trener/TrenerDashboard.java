package com.trener.view.trener;

import com.trener.MainApp;
import com.trener.model.*;
import com.trener.model.enums.Status;
import com.trener.repository.DataStore;
import com.trener.service.*;
import com.trener.view.ViewUtils;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.awt.Desktop;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

public class TrenerDashboard {

    private final Trener trener;
    private final DataStore store = DataStore.getInstance();
    private final ZahtevService zahtevService   = new ZahtevService();
    private final TreningService treningService = new TreningService();
    private final ChatService chatService       = new ChatService();

    private BorderPane root;
    private StackPane contentArea;
    private Button activeNavBtn;

    public TrenerDashboard(Trener trener) { this.trener = trener; buildUI(); }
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
                "-fx-text-fill:#22C55E;-fx-padding:0 0 8 0;");

        VBox userInfo = new VBox(2);
        Label nameL = new Label(trener.getPunoIme());
        nameL.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;-fx-text-fill:#F1F5F9;-fx-font-size:13px;");
        Label roleL = ViewUtils.mutedLabel("Trener · " + trener.getSpecijalnost());
        userInfo.getChildren().addAll(nameL, roleL);

        Separator sep = new Separator();

        String[][] navItems = {
            {"\uD83C\uDFE0", "Dashboard",   "dashboard"},
            {"\uD83D\uDCE8", "Zahtevi",     "zahtevi"},
            {"\uD83C\uDFCB", "Moje vezbe",  "vezbe"},
            {"\uD83D\uDCCB", "Treninzi",    "treninzi"},
            {"\uD83D\uDCAC", "Chat",        "chat"}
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

        sidebar.getChildren().addAll(logo, userInfo, sep, navBox, spacer, logoutBtn);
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
            case "zahtevi"   -> contentArea.getChildren().add(buildZahteviPage());
            case "vezbe"     -> contentArea.getChildren().add(buildVezbePage());
            case "treninzi"  -> contentArea.getChildren().add(buildTreninziPage());
            case "chat"      -> contentArea.getChildren().add(buildChatPage());
        }
    }

    // ── DASHBOARD ─────────────────────────────────────────────────────────────
    private ScrollPane buildDashboardPage() {
        VBox page = new VBox(24);
        page.setPadding(new Insets(32));

        Label waveIcon = new Label("👋");
        waveIcon.setStyle("-fx-font-size:26px;");
        Label titleText = ViewUtils.titleLabel("Zdravo, " + trener.getIme() + "!");
        HBox title = new HBox(10, waveIcon, titleText);
        title.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        Label sub   = ViewUtils.mutedLabel("Pregled tvog profila i aktivnosti");

        HBox stats = new HBox(16);
        long cekajuci = zahtevService.getCekajuciZahteviZaTrenera(trener).size();
        stats.getChildren().addAll(
            ViewUtils.statCard(String.valueOf(trener.getKlijenti().size()), "Aktivnih klijenata"),
            ViewUtils.statCard(String.valueOf(trener.getVezbe().size()),    "Vezbi"),
            ViewUtils.statCard(String.valueOf(cekajuci),                   "Zahteva na cekanju"),
            ViewUtils.statCard(trener.getProsecnaOcena() > 0
                    ? "★ " + String.format("%.1f", trener.getProsecnaOcena()).replace(".", ",") : "—", "Prosecna ocena")
        );

        VBox profileCard = ViewUtils.card();
        Label profTitle = ViewUtils.sectionLabel("MOJ PROFIL");
        Label bioLbl = new Label(trener.getBiografija());
        bioLbl.setStyle("-fx-text-fill:#94A3B8;-fx-font-family:'Inter';-fx-font-size:13px;");
        bioLbl.setWrapText(true);
        profileCard.getChildren().addAll(profTitle, bioLbl);

        Label klijentiTitle = ViewUtils.sectionLabel("MOJI KLIJENTI");
        VBox klijentiBox = new VBox(8);
        if (trener.getKlijenti().isEmpty()) {
            klijentiBox.getChildren().add(ViewUtils.mutedLabel("Jos nemas klijenata."));
        } else {
            for (Klijent k : trener.getKlijenti()) {
                HBox row = new HBox(12);
                row.setAlignment(Pos.CENTER_LEFT);
                row.getStyleClass().add("card");
                row.setPadding(new Insets(12, 16, 12, 16));
                VBox info = new VBox(2);
                Label nl = new Label(k.getPunoIme());
                nl.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;-fx-text-fill:#F1F5F9;");
                Label dl = ViewUtils.mutedLabel(k.getTipVezbanja() + " · " + k.getBrojTreningaNedeljno() + "x nedeljno");
                info.getChildren().addAll(nl, dl);
                row.getChildren().add(info);
                klijentiBox.getChildren().add(row);
            }
        }

        page.getChildren().addAll(title, sub, stats, profileCard, klijentiTitle, klijentiBox);
        return scrollWrap(page);
    }

    // ── ZAHTEVI ───────────────────────────────────────────────────────────────
    private ScrollPane buildZahteviPage() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(32));
        Label title = ViewUtils.titleLabel("Zahtevi klijenata");
        VBox zahteviBox = new VBox(12);
        refreshZahtevi(zahteviBox);
        page.getChildren().addAll(title, zahteviBox);
        return scrollWrap(page);
    }

    private void refreshZahtevi(VBox container) {
        container.getChildren().clear();
        var zahtevi = zahtevService.getZahteviZaTrenera(trener);
        if (zahtevi.isEmpty()) { container.getChildren().add(ViewUtils.mutedLabel("Nema zahteva.")); return; }
        for (Zahtev z : zahtevi) {
            VBox card = new VBox(10);
            card.getStyleClass().add("card");
            card.setPadding(new Insets(16));

            HBox header = new HBox(12);
            header.setAlignment(Pos.CENTER_LEFT);
            Label nameL = new Label(z.getKlijent().getPunoIme());
            nameL.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;-fx-text-fill:#F1F5F9;-fx-font-size:14px;");
            Region sp = ViewUtils.spacer();
            String bt = z.getStatus() == Status.PRIHVACEN ? "green" :
                        z.getStatus() == Status.ODBIJEN   ? "red"   : "yellow";
            Label statusL = ViewUtils.statusBadge(z.getStatus().toString(), bt);
            header.getChildren().addAll(nameL, sp, statusL);

            Klijent k = z.getKlijent();
            String zdStr = (k.getZdravstveniProblemi() != null && !k.getZdravstveniProblemi().isBlank())
                    ? " · ZDRAVLJE: " + k.getZdravstveniProblemi() : "";
            Label detailL = ViewUtils.mutedLabel(k.getTipVezbanja() + " · " + k.getBrojTreningaNedeljno() + "x nedeljno" + zdStr);

            card.getChildren().addAll(header, detailL);

            if (z.getStatus() == Status.NA_CEKANJU) {
                HBox btnRow = new HBox(8);
                Button prBtn = ViewUtils.primaryButton("Prihvati");
                prBtn.setMaxWidth(Region.USE_PREF_SIZE);
                Button odBtn = ViewUtils.dangerButton("Odbij");
                prBtn.setOnAction(e -> { zahtevService.prihvatiZahtev(z); refreshZahtevi(container); });
                odBtn.setOnAction(e -> { zahtevService.odbijZahtev(z);    refreshZahtevi(container); });
                btnRow.getChildren().addAll(prBtn, odBtn);
                card.getChildren().add(btnRow);
            }
            container.getChildren().add(card);
        }
    }

    // ── VEZBE ─────────────────────────────────────────────────────────────────
    private ScrollPane buildVezbePage() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(32));
        Label title = ViewUtils.titleLabel("Moje vezbe");

        VBox formCard = ViewUtils.card();
        Label formTitle = ViewUtils.sectionLabel("DODAJ NOVU VEZBU");

        TextField nazivF = ViewUtils.styledTextField("Naziv vezbe");
        nazivF.setMaxWidth(Double.MAX_VALUE);
        TextArea napomenaA = ViewUtils.styledTextArea("Napomena / opis...");
        napomenaA.setPrefRowCount(2);
        napomenaA.setMaxWidth(Double.MAX_VALUE);
        TextField videoF = ViewUtils.styledTextField("Video link (YouTube URL)");
        videoF.setMaxWidth(Double.MAX_VALUE);

        ComboBox<Sprava> spravaCombo = new ComboBox<>();
        spravaCombo.getItems().add(null);
        spravaCombo.getItems().addAll(store.getSprave());
        spravaCombo.setPromptText("Sprava (opcionalno)");
        spravaCombo.setMaxWidth(Double.MAX_VALUE);

        ComboBox<Rekvizit> rekvizitCombo = new ComboBox<>();
        rekvizitCombo.getItems().add(null);
        rekvizitCombo.getItems().addAll(store.getRekviziti());
        rekvizitCombo.setPromptText("Rekvizit (opcionalno)");
        rekvizitCombo.setMaxWidth(Double.MAX_VALUE);

        Label errLbl = ViewUtils.errorLabel();
        Button addBtn = ViewUtils.primaryButton("+ Dodaj vezbu");
        addBtn.setMaxWidth(Region.USE_PREF_SIZE);
        formCard.getChildren().addAll(formTitle, nazivF, napomenaA, videoF, spravaCombo, rekvizitCombo, errLbl, addBtn);

        Label listTitle = ViewUtils.sectionLabel("LISTA VEZBI (" + trener.getVezbe().size() + ")");
        VBox vezbeBox = new VBox(8);
        refreshVezbeList(vezbeBox, listTitle);

        addBtn.setOnAction(e -> {
            errLbl.setText("");
            if (nazivF.getText().isBlank()) { errLbl.setText("Naziv je obavezan!"); return; }
            treningService.kreirajVezbu(trener, nazivF.getText().trim(),
                    napomenaA.getText().trim(), videoF.getText().trim(),
                    spravaCombo.getValue(), rekvizitCombo.getValue());
            nazivF.clear(); napomenaA.clear(); videoF.clear();
            spravaCombo.setValue(null); rekvizitCombo.setValue(null);
            refreshVezbeList(vezbeBox, listTitle);
        });

        page.getChildren().addAll(title, formCard, listTitle, vezbeBox);
        return scrollWrap(page);
    }

    private void refreshVezbeList(VBox container, Label countLabel) {
        container.getChildren().clear();
        countLabel.setText("LISTA VEZBI (" + trener.getVezbe().size() + ")");
        if (trener.getVezbe().isEmpty()) { container.getChildren().add(ViewUtils.mutedLabel("Nema vezbi.")); return; }
        for (Vezba v : trener.getVezbe()) {
            HBox row = new HBox(12);
            row.setAlignment(Pos.CENTER_LEFT);
            row.getStyleClass().add("card");
            row.setPadding(new Insets(12, 16, 12, 16));

            VBox info = new VBox(4);
            Label nameL = new Label(v.getNaziv());
            nameL.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;-fx-text-fill:#F1F5F9;");
            info.getChildren().add(nameL);
            String meta = "";
            if (v.getSprava()   != null) meta += "Sprava: "    + v.getSprava().getNaziv()    + "  ";
            if (v.getRekvizit() != null) meta += "Rekvizit: "  + v.getRekvizit().getNaziv();
            if (!meta.isBlank()) info.getChildren().add(ViewUtils.mutedLabel(meta.trim()));

            Region sp = ViewUtils.spacer();

            HBox btns = new HBox(8);
            // YouTube button — samo ako postoji link
            if (v.getVideoLink() != null && !v.getVideoLink().isBlank()) {
                Button ytBtn = new Button("Pogledaj video");
                ytBtn.getStyleClass().add("btn-secondary");
                ytBtn.setOnAction(e -> openUrl(v.getVideoLink()));
                btns.getChildren().add(ytBtn);
            }
            Button delBtn = ViewUtils.dangerButton("Obrisi");
            delBtn.setOnAction(e -> {
                if (ViewUtils.showConfirm("Brisanje", "Obrisati vezbu '" + v.getNaziv() + "'?")) {
                    treningService.obrisiVezbu(trener, v);
                    refreshVezbeList(container, countLabel);
                }
            });
            btns.getChildren().add(delBtn);
            btns.setAlignment(Pos.CENTER_RIGHT);

            row.getChildren().addAll(info, sp, btns);
            container.getChildren().add(row);
        }
    }

    // ── TRENINZI ──────────────────────────────────────────────────────────────
    private ScrollPane buildTreninziPage() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(32));
        Label title = ViewUtils.titleLabel("Kreiraj trening");

        if (trener.getKlijenti().isEmpty()) {
            page.getChildren().addAll(title, ViewUtils.mutedLabel("Nemas klijenata. Prihvati zahtev da bi kreirao treninge."));
            return scrollWrap(page);
        }

        VBox formCard = ViewUtils.card();
        Label formTitle = ViewUtils.sectionLabel("NOVI TRENING");

        ComboBox<Klijent> klijentCombo = new ComboBox<>();
        klijentCombo.getItems().addAll(trener.getKlijenti());
        klijentCombo.setPromptText("Izaberi klijenta");
        klijentCombo.setMaxWidth(Double.MAX_VALUE);

        TextField nazivF = ViewUtils.styledTextField("Naziv treninga");
        nazivF.setMaxWidth(Double.MAX_VALUE);
        TextArea opisA = ViewUtils.styledTextArea("Opis treninga...");
        opisA.setPrefRowCount(2);
        opisA.setMaxWidth(Double.MAX_VALUE);

        Label stavkeTitle = ViewUtils.sectionLabel("VEZBE U TRENINGU");
        VBox stavkeBox = new VBox(8);
        List<StavkaTreninga> stavke = new ArrayList<>();

        HBox addStavkaRow = new HBox(8);
        addStavkaRow.setAlignment(Pos.CENTER_LEFT);
        ComboBox<Vezba> vezbaCombo = new ComboBox<>();
        vezbaCombo.getItems().addAll(trener.getVezbe());
        vezbaCombo.setPromptText("Vezba");
        HBox.setHgrow(vezbaCombo, Priority.ALWAYS);

        Spinner<Integer> ponSp = new Spinner<>(1, 100, 10); ponSp.setPrefWidth(80);
        Spinner<Integer> serSp = new Spinner<>(1, 20,  3);  serSp.setPrefWidth(80);
        Spinner<Integer> vrSp  = new Spinner<>(1, 120, 5);  vrSp.setPrefWidth(80);

        Label lPon = styledLbl("Pon:");
        Label lSer = styledLbl("Ser:");
        Label lVr  = styledLbl("min:");

        Button addStBtn = ViewUtils.secondaryButton("+ Dodaj");
        addStavkaRow.getChildren().addAll(vezbaCombo, lPon, ponSp, lSer, serSp, lVr, vrSp, addStBtn);

        addStBtn.setOnAction(e -> {
            if (vezbaCombo.getValue() == null) return;
            StavkaTreninga s = treningService.kreirajStavku(
                    vezbaCombo.getValue(), ponSp.getValue(), serSp.getValue(), vrSp.getValue());
            stavke.add(s);
            HBox sRow = new HBox(8);
            sRow.setAlignment(Pos.CENTER_LEFT);
            sRow.setStyle("-fx-background-color:#1A2744;-fx-padding:8 12;-fx-background-radius:8;");
            Label sLbl = new Label(s.toString());
            sLbl.setStyle("-fx-text-fill:#E2E8F0;-fx-font-family:'Inter';");
            Button rm = new Button("X"); rm.setStyle("-fx-background-color:transparent;-fx-text-fill:#F87171;-fx-cursor:hand;");
            rm.setOnAction(re -> { stavke.remove(s); stavkeBox.getChildren().remove(sRow); });
            sRow.getChildren().addAll(sLbl, ViewUtils.spacer(), rm);
            stavkeBox.getChildren().add(sRow);
            vezbaCombo.setValue(null);
        });

        Label errLbl = ViewUtils.errorLabel();
        Button kreirajBtn = ViewUtils.primaryButton("Kreiraj i dodeli trening");
        kreirajBtn.setMaxWidth(Region.USE_PREF_SIZE);

        formCard.getChildren().addAll(formTitle, klijentCombo, nazivF, opisA,
                stavkeTitle, addStavkaRow, stavkeBox, errLbl, kreirajBtn);

        Label kreatedTitle = ViewUtils.sectionLabel("KREIRANI TRENINZI");
        VBox kreatedBox = new VBox(8);
        refreshKreiraniTreninzi(kreatedBox);

        kreirajBtn.setOnAction(e -> {
            errLbl.setText("");
            if (klijentCombo.getValue() == null) { errLbl.setText("Izaberi klijenta!"); return; }
            if (nazivF.getText().isBlank())       { errLbl.setText("Unesi naziv!");     return; }
            if (stavke.isEmpty())                 { errLbl.setText("Dodaj barem jednu vezbu!"); return; }
            treningService.kreirajTrening(trener, klijentCombo.getValue(),
                    nazivF.getText().trim(), opisA.getText().trim(), new ArrayList<>(stavke));
            ViewUtils.showAlert("Uspesno!", "Trening je kreiran i dodeljen klijentu.", Alert.AlertType.INFORMATION);
            nazivF.clear(); opisA.clear(); stavke.clear(); stavkeBox.getChildren().clear();
            klijentCombo.setValue(null);
            refreshKreiraniTreninzi(kreatedBox);
        });

        page.getChildren().addAll(title, formCard, kreatedTitle, kreatedBox);
        return scrollWrap(page);
    }

    private void refreshKreiraniTreninzi(VBox container) {
        container.getChildren().clear();
        List<Trening> svi = new ArrayList<>();
        for (Klijent k : trener.getKlijenti()) svi.addAll(k.getTreninzi());
        if (svi.isEmpty()) { container.getChildren().add(ViewUtils.mutedLabel("Nema kreiranih treninga.")); return; }
        for (Trening t : svi) {
            VBox card = new VBox(8);
            card.getStyleClass().add("card");
            card.setPadding(new Insets(14, 16, 14, 16));

            HBox header = new HBox(8);
            header.setAlignment(Pos.CENTER_LEFT);
            Label nL = new Label(t.getNaziv());
            nL.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;-fx-text-fill:#F1F5F9;");
            Region sp = ViewUtils.spacer();
            Label stL = ViewUtils.statusBadge(t.isOdradjen() ? "Odradjen" : "Na cekanju", t.isOdradjen() ? "green" : "yellow");
            header.getChildren().addAll(nL, sp, stL);

            Label stavkeLbl = ViewUtils.mutedLabel(t.getStavke().size() + " vezbi · " + t.getDatumDodele());
            card.getChildren().addAll(header, stavkeLbl);

            var oceneT = store.getOcene().stream()
                    .filter(o -> o.getTrening() != null && o.getTrening().getId() == t.getId()).toList();
            for (Ocena o : oceneT) {
                String stars = "★".repeat(o.getVrednost()) + "☆".repeat(5 - o.getVrednost());
                Label oL = new Label(stars + " — " + (o.getKomentar().isBlank() ? "" : o.getKomentar()));
                oL.setStyle("-fx-font-size:13px;-fx-text-fill:#FDE047;");
                card.getChildren().add(oL);
            }
            container.getChildren().add(card);
        }
    }

    // ── CHAT ─────────────────────────────────────────────────────────────────
    private ScrollPane buildChatPage() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(32));
        Label title = ViewUtils.titleLabel("Chat sa klijentima");

        if (trener.getKlijenti().isEmpty()) {
            page.getChildren().addAll(title, ViewUtils.mutedLabel("Nemas klijenata za chat."));
            return scrollWrap(page);
        }

        ComboBox<Klijent> klijentCombo = new ComboBox<>();
        klijentCombo.getItems().addAll(trener.getKlijenti());
        klijentCombo.setPromptText("Izaberi klijenta");
        klijentCombo.setMaxWidth(300);

        VBox chatBox = new VBox(10);
        chatBox.setStyle("-fx-background-color:#213060;-fx-background-radius:12;-fx-padding:16;");
        chatBox.setPrefHeight(360);
        ScrollPane chatScroll = new ScrollPane(chatBox);
        chatScroll.setFitToWidth(true);
        chatScroll.setPrefHeight(360);
        chatScroll.setStyle("-fx-background-color:transparent;-fx-border-color:transparent;");

        HBox inputRow = new HBox(8);
        TextField msgField = ViewUtils.styledTextField("Napisi poruku...");
        HBox.setHgrow(msgField, Priority.ALWAYS);
        Button sendBtn = ViewUtils.primaryButton("Pošalji");
        sendBtn.setMaxWidth(Region.USE_PREF_SIZE);
        inputRow.getChildren().addAll(msgField, sendBtn);

        klijentCombo.setOnAction(e -> {
            if (klijentCombo.getValue() != null)
                renderChat(chatBox, trener, klijentCombo.getValue());
        });
        sendBtn.setOnAction(e -> {
            if (klijentCombo.getValue() == null || msgField.getText().isBlank()) return;
            chatService.posaljiPoruku(trener, klijentCombo.getValue(), msgField.getText().trim());
            msgField.clear();
            renderChat(chatBox, trener, klijentCombo.getValue());
        });
        msgField.setOnAction(e -> sendBtn.fire());

        page.getChildren().addAll(title, klijentCombo, chatScroll, inputRow);
        return scrollWrap(page);
    }

    private void renderChat(VBox chatBox, Korisnik ja, Korisnik drugi) {
        chatBox.getChildren().clear();
        var poruke = chatService.getPoruke(ja, drugi);
        if (poruke.isEmpty()) {
            chatBox.getChildren().add(ViewUtils.mutedLabel("Nema poruka. Pošalji prvu poruku!"));
            return;
        }
        for (Poruka p : poruke) {
            boolean mine = p.getPosiljalac().getId() == ja.getId();
            // HH:mm — bez sekundi
            String vreme = String.format("%02d:%02d",
                    p.getDatumSlanja().getHour(), p.getDatumSlanja().getMinute());

            HBox wrapper = new HBox();
            VBox bubble = new VBox(3);

            Label msgLbl = new Label(p.getSadrzaj());
            msgLbl.setWrapText(true);
            msgLbl.setMaxWidth(420);

            Label timeLbl = new Label(vreme);

            if (mine) {
                msgLbl.setStyle("-fx-text-fill:#0F172A;-fx-font-family:'Inter';-fx-font-size:13px;");
                timeLbl.getStyleClass().add("msg-sent-time");
                bubble.setStyle("-fx-background-color:#22C55E;-fx-background-radius:16 16 4 16;-fx-padding:10 14;");
                bubble.getChildren().addAll(msgLbl, timeLbl);
                wrapper.setAlignment(Pos.CENTER_RIGHT);
            } else {
                msgLbl.setStyle("-fx-text-fill:#E2E8F0;-fx-font-family:'Inter';-fx-font-size:13px;");
                timeLbl.getStyleClass().add("msg-recv-time");
                bubble.setStyle("-fx-background-color:#2D3F6B;-fx-background-radius:16 16 16 4;-fx-padding:10 14;");
                bubble.getChildren().addAll(msgLbl, timeLbl);
                wrapper.setAlignment(Pos.CENTER_LEFT);
            }
            wrapper.getChildren().add(bubble);
            chatBox.getChildren().add(wrapper);
        }
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private Label styledLbl(String text) {
        Label l = new Label(text);
        l.setStyle("-fx-text-fill:#94A3B8;-fx-font-size:11px;-fx-font-family:'Inter';");
        return l;
    }

    private void openUrl(String url) {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE))
                Desktop.getDesktop().browse(new URI(url));
        } catch (Exception ex) {
            ViewUtils.showAlert("Greška", "Ne mogu da otvorim link: " + url, Alert.AlertType.ERROR);
        }
    }

    private ScrollPane scrollWrap(VBox page) {
        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color:transparent;-fx-border-color:transparent;");
        return scroll;
    }
}
