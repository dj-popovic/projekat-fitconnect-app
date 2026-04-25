package com.trener.view.klijent;

import com.trener.MainApp;
import com.trener.model.*;
import com.trener.repository.DataStore;
import com.trener.service.*;
import com.trener.view.ViewUtils;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.awt.Desktop;
import java.net.URI;

public class KlijentDashboard {

    private final Klijent klijent;
    private final DataStore store          = DataStore.getInstance();
    private final ZahtevService zahtevSvc  = new ZahtevService();
    private final TreningService treningSvc = new TreningService();
    private final OcenaService ocenaSvc    = new OcenaService();
    private final ChatService chatSvc      = new ChatService();

    private BorderPane root;
    private StackPane contentArea;
    private Button activeNavBtn;

    public KlijentDashboard(Klijent klijent) { this.klijent = klijent; buildUI(); }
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
        Label nameL = new Label(klijent.getPunoIme());
        nameL.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;-fx-text-fill:#F1F5F9;-fx-font-size:13px;");
        String trenerTxt = klijent.imaAktivnogTrenera() ? klijent.getTrener().getPunoIme() : "Bez trenera";
        Label roleL = ViewUtils.mutedLabel("Klijent · " + trenerTxt);
        userInfo.getChildren().addAll(nameL, roleL);

        Separator sep = new Separator();

        String[][] navItems = {
            {"\uD83C\uDFE0", "Dashboard",        "dashboard"},
            {"\uD83D\uDD0D", "Pronadji trenera", "treneri"},
            {"\uD83D\uDCCB", "Moji treninzi",    "treninzi"},
            {"\uD83D\uDCAC", "Chat",             "chat"},
            {"\u2B50", "Moje ocene",       "ocene"}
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
            case "treneri"   -> contentArea.getChildren().add(buildTreneriPage());
            case "treninzi"  -> contentArea.getChildren().add(buildTreninziPage());
            case "chat"      -> contentArea.getChildren().add(buildChatPage());
            case "ocene"     -> contentArea.getChildren().add(buildOcenePage());
        }
    }

    // ── DASHBOARD ─────────────────────────────────────────────────────────────
    private ScrollPane buildDashboardPage() {
        VBox page = new VBox(24);
        page.setPadding(new Insets(32));

        Label waveIcon = new Label("👋");
        waveIcon.setStyle("-fx-font-size:26px;");
        Label titleText = ViewUtils.titleLabel("Zdravo, " + klijent.getIme() + "!");
        HBox title = new HBox(10, waveIcon, titleText);
        title.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        long odradjeni  = klijent.getTreninzi().stream().filter(Trening::isOdradjen).count();
        long cekaju     = klijent.getTreninzi().stream().filter(t -> !t.isOdradjen()).count();
        HBox stats = new HBox(16);
        stats.getChildren().addAll(
            ViewUtils.statCard(String.valueOf(klijent.getTreninzi().size()), "Ukupno treninga"),
            ViewUtils.statCard(String.valueOf(odradjeni), "Odradjenih"),
            ViewUtils.statCard(String.valueOf(cekaju),    "Na cekanju")
        );

        VBox profileCard = ViewUtils.card();
        Label profTitle = ViewUtils.sectionLabel("MOJ PROFIL");
        HBox bodyRow = new HBox(24);
        bodyRow.getChildren().addAll(
            infoItem("Visina",        klijent.getVisina() + " cm"),
            infoItem("Masa",          klijent.getMasa()   + " kg"),
            infoItem("Tip vezbanja",  klijent.getTipVezbanja().toString()),
            infoItem("Treninzi/ned.", String.valueOf(klijent.getBrojTreningaNedeljno()))
        );
        profileCard.getChildren().addAll(profTitle, bodyRow);
        if (klijent.getZdravstveniProblemi() != null && !klijent.getZdravstveniProblemi().isBlank()) {
            Label zdLbl = new Label("Napomena: " + klijent.getZdravstveniProblemi());
            zdLbl.setStyle("-fx-text-fill:#FDE047;-fx-font-family:'Inter';-fx-font-size:12px;");
            profileCard.getChildren().add(zdLbl);
        }

        VBox trenerCard = ViewUtils.card();
        Label trenerTitle = ViewUtils.sectionLabel("MOJ TRENER");
        if (klijent.imaAktivnogTrenera()) {
            Trener t = klijent.getTrener();
            Label nameL = new Label(t.getPunoIme());
            nameL.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;-fx-text-fill:#F1F5F9;-fx-font-size:15px;");
            Label specL = ViewUtils.mutedLabel(t.getSpecijalnost());
            String ocStr = t.getProsecnaOcena() > 0
                    ? "★ " + String.format("%.1f", t.getProsecnaOcena()).replace(".", ",") : "Jos nema ocena";
            Label ocL = new Label(ocStr);
            ocL.setStyle("-fx-font-size:14px;-fx-font-weight:bold;-fx-text-fill:#FDE047;");
            trenerCard.getChildren().addAll(trenerTitle, nameL, specL, ocL);
        } else {
            trenerCard.getChildren().addAll(trenerTitle, ViewUtils.mutedLabel("Jos nemas trenera. Pošalji zahtev!"));
        }

        page.getChildren().addAll(title, stats, profileCard, trenerCard);
        return scrollWrap(page);
    }

    private VBox infoItem(String label, String value) {
        VBox box = new VBox(2);
        box.getChildren().addAll(ViewUtils.mutedLabel(label), new Label(value) {{
            setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;-fx-text-fill:#F1F5F9;-fx-font-size:14px;");
        }});
        return box;
    }

    // ── PRONAĐI TRENERA ───────────────────────────────────────────────────────
    private ScrollPane buildTreneriPage() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(32));

        Label title = ViewUtils.titleLabel("Pronadji trenera");
        Label sub   = ViewUtils.mutedLabel("Pošalji zahtev treneru kod kojeg zelis da vezbaš");

        VBox treneriBox = new VBox(12);
        for (Trener t : store.getTreneri()) {
            VBox card = new VBox(10);
            card.getStyleClass().add("card");
            card.setPadding(new Insets(16));

            HBox header = new HBox(12);
            header.setAlignment(Pos.CENTER_LEFT);
            VBox info = new VBox(4);
            Label nameL = new Label(t.getPunoIme());
            nameL.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;-fx-text-fill:#F1F5F9;-fx-font-size:15px;");
            Label specL = ViewUtils.mutedLabel(t.getSpecijalnost() + " · " + t.getKlijenti().size() + " klijenata");
            info.getChildren().addAll(nameL, specL);
            Region sp = ViewUtils.spacer();
            String ocStr = t.getProsecnaOcena() > 0
                    ? "★ " + String.format("%.1f", t.getProsecnaOcena()).replace(".", ",") : "Bez ocene";
            Label ocL = new Label(ocStr);
            ocL.setStyle("-fx-font-size:16px;-fx-font-weight:bold;-fx-text-fill:#FDE047;");
            header.getChildren().addAll(info, sp, ocL);

            Label bioL = new Label(t.getBiografija());
            bioL.setStyle("-fx-text-fill:#94A3B8;-fx-font-size:12px;-fx-font-family:'Inter';");
            bioL.setWrapText(true);

            card.getChildren().addAll(header, bioL);

            boolean vecImaTrenera  = klijent.imaAktivnogTrenera();
            boolean zahtevCekanje  = zahteviPoslati(t);
            boolean ovajTrener     = vecImaTrenera && klijent.getTrener().getId() == t.getId();

            if (ovajTrener) {
                card.getChildren().add(ViewUtils.statusBadge("Tvoj trener", "green"));
            } else if (zahtevCekanje) {
                card.getChildren().add(ViewUtils.statusBadge("Zahtev poslat", "yellow"));
            } else if (!vecImaTrenera) {
                Button sendBtn = ViewUtils.primaryButton("Pošalji zahtev");
                sendBtn.setMaxWidth(Region.USE_PREF_SIZE);
                sendBtn.setOnAction(e -> {
                    try {
                        zahtevSvc.posaljiZahtev(klijent, t);
                        ViewUtils.showAlert("Uspesno!", "Zahtev je poslat treneru " + t.getPunoIme(), Alert.AlertType.INFORMATION);
                        showPage("treneri");
                    } catch (Exception ex) {
                        ViewUtils.showAlert("Greška", ex.getMessage(), Alert.AlertType.ERROR);
                    }
                });
                card.getChildren().add(sendBtn);
            }
            treneriBox.getChildren().add(card);
        }

        page.getChildren().addAll(title, sub, treneriBox);
        return scrollWrap(page);
    }

    private boolean zahteviPoslati(Trener t) {
        return klijent.getZahtevi().stream()
                .anyMatch(z -> z.getTrener().getId() == t.getId()
                        && z.getStatus() == com.trener.model.enums.Status.NA_CEKANJU);
    }

    // ── TRENINZI ──────────────────────────────────────────────────────────────
    private ScrollPane buildTreninziPage() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(32));
        Label title = ViewUtils.titleLabel("Moji treninzi");

        if (klijent.getTreninzi().isEmpty()) {
            page.getChildren().addAll(title, ViewUtils.mutedLabel("Trener jos nije kreirao treninge za tebe."));
            return scrollWrap(page);
        }

        VBox treninziBox = new VBox(12);
        refreshTreninziList(treninziBox);
        page.getChildren().addAll(title, treninziBox);
        return scrollWrap(page);
    }

    private void refreshTreninziList(VBox container) {
        container.getChildren().clear();
        for (Trening t : klijent.getTreninzi()) {
            VBox card = new VBox(12);
            card.getStyleClass().add("card");
            card.setPadding(new Insets(16));

            HBox header = new HBox(8);
            header.setAlignment(Pos.CENTER_LEFT);
            Label nameL = new Label(t.getNaziv());
            nameL.setStyle("-fx-font-family:'Poppins';-fx-font-weight:bold;-fx-text-fill:#F1F5F9;-fx-font-size:15px;");
            Region sp = ViewUtils.spacer();
            Label stL = ViewUtils.statusBadge(t.isOdradjen() ? "Odradjen" : "Na cekanju", t.isOdradjen() ? "green" : "yellow");
            header.getChildren().addAll(nameL, sp, stL);

            card.getChildren().add(header);
            if (t.getOpis() != null && !t.getOpis().isBlank()) {
                Label opisL = ViewUtils.mutedLabel(t.getOpis());
                opisL.setWrapText(true);
                card.getChildren().add(opisL);
            }

            // Stavke
            VBox stavkeBox = new VBox(6);
            stavkeBox.setStyle("-fx-background-color:#1A2744;-fx-background-radius:8;-fx-padding:10;");
            for (StavkaTreninga s : t.getStavke()) {
                HBox sRow = new HBox(12);
                sRow.setAlignment(Pos.CENTER_LEFT);
                Label sNameL = new Label("- " + s.getVezba().getNaziv());
                sNameL.setStyle("-fx-text-fill:#E2E8F0;-fx-font-family:'Inter';-fx-font-size:13px;");
                Label sDetL = ViewUtils.mutedLabel(s.getBrojSerija() + " ser x " + s.getBrojPonavljanja() + " pon · " + s.getVreme() + " min");
                sRow.getChildren().addAll(sNameL, ViewUtils.spacer(), sDetL);

                // YouTube link ako postoji
                HBox sActions = new HBox(8);
                sActions.setAlignment(Pos.CENTER_LEFT);
                sActions.getChildren().add(sRow);

                if (s.getVezba().getVideoLink() != null && !s.getVezba().getVideoLink().isBlank()) {
                    Button ytBtn = new Button("Video");
                    ytBtn.getStyleClass().add("btn-secondary");
                    ytBtn.setStyle("-fx-font-size:11px;-fx-padding:3 10 3 10;");
                    ytBtn.setOnAction(e -> openUrl(s.getVezba().getVideoLink()));
                    sRow.getChildren().add(ytBtn);
                }

                // Ocena vezbe ako je odradjen
                if (t.isOdradjen()) {
                    boolean vecOcenjena = klijent.getOcene().stream()
                            .anyMatch(o -> o.getVezba() != null && o.getVezba().getId() == s.getVezba().getId());
                    if (!vecOcenjena) {
                        stavkeBox.getChildren().add(sRow);
                        HBox ocenaRow = buildVezbaOcenaRow(klijent, s.getVezba(), container);
                        stavkeBox.getChildren().add(ocenaRow);
                    } else {
                        Ocena existO = klijent.getOcene().stream()
                                .filter(o -> o.getVezba() != null && o.getVezba().getId() == s.getVezba().getId())
                                .findFirst().orElse(null);
                        stavkeBox.getChildren().add(sRow);
                        if (existO != null) {
                            Label ocL = new Label("Tvoja ocena: " + "★".repeat(existO.getVrednost()) + "☆".repeat(5 - existO.getVrednost()));
                            ocL.setStyle("-fx-font-size:14px;-fx-text-fill:#FDE047;-fx-padding:0 0 0 16;");
                            stavkeBox.getChildren().add(ocL);
                        }
                    }
                } else {
                    stavkeBox.getChildren().add(sRow);
                }
            }
            card.getChildren().add(stavkeBox);

            // Akcije
            if (!t.isOdradjen()) {
                Button ozBtn = ViewUtils.primaryButton("Oznaci kao odradjen");
                ozBtn.setMaxWidth(Region.USE_PREF_SIZE);
                ozBtn.setOnAction(e -> { treningSvc.oznaciTreningKaoOdradjen(t); refreshTreninziList(container); });
                card.getChildren().add(ozBtn);
            } else {
                // Ocena treninga
                boolean vecOcenjenT = klijent.getOcene().stream()
                        .anyMatch(o -> o.getTrening() != null && o.getTrening().getId() == t.getId());
                if (!vecOcenjenT) {
                    card.getChildren().add(buildTreningOcenaBox(klijent, t, container));
                } else {
                    Ocena o = klijent.getOcene().stream()
                            .filter(oc -> oc.getTrening() != null && oc.getTrening().getId() == t.getId())
                            .findFirst().orElse(null);
                    if (o != null) {
                        HBox row = new HBox(8);
                        row.setAlignment(Pos.CENTER_LEFT);
                        row.getChildren().addAll(
                                ViewUtils.statusBadge("Ocenjen: " + "★".repeat(o.getVrednost()), "green"),
                                ViewUtils.mutedLabel(o.getKomentar().isBlank() ? "" : "\"" + o.getKomentar() + "\"")
                        );
                        card.getChildren().add(row);
                    }
                }
            }
            container.getChildren().add(card);
        }
    }

    private HBox buildVezbaOcenaRow(Klijent k, Vezba vezba, VBox container) {
        HBox row = new HBox(6);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(4, 0, 4, 16));
        Label lbl = new Label("Oceni vezbu:");
        lbl.setStyle("-fx-text-fill:#64748B;-fx-font-size:11px;-fx-font-family:'Inter';");
        row.getChildren().add(lbl);
        final int[] sel = {0};
        Button[] btns = new Button[5];
        for (int i = 0; i < 5; i++) {
            final int stars = i + 1;
            Button b = new Button("★");
            b.setStyle("-fx-background-color:#2D3F6B;-fx-text-fill:#94A3B8;-fx-cursor:hand;-fx-padding:2 7 2 7;-fx-background-radius:6;-fx-font-size:16px;");
            b.setOnAction(ev -> {
                sel[0] = stars;
                for (int j = 0; j < 5; j++) {
                    boolean act = j < stars;
                    btns[j].setStyle("-fx-background-color:" + (act ? "#22C55E" : "#2D3F6B") +
                            ";-fx-text-fill:" + (act ? "#0F172A" : "#94A3B8") +
                            ";-fx-cursor:hand;-fx-padding:2 7 2 7;-fx-background-radius:6;-fx-font-size:16px;");
                }
            });
            btns[i] = b;
            row.getChildren().add(b);
        }
        TextField komF = ViewUtils.styledTextField("Komentar...");
        komF.setPrefWidth(140);
        Button saveBtn = new Button("OK");
        saveBtn.getStyleClass().add("btn-secondary");
        saveBtn.setOnAction(e -> {
            if (sel[0] == 0) { ViewUtils.showAlert("Greška", "Izaberi ocenu!", Alert.AlertType.WARNING); return; }
            ocenaSvc.oceniVezbu(k, vezba, sel[0], komF.getText().trim());
            refreshTreninziList(container);
        });
        row.getChildren().addAll(komF, saveBtn);
        return row;
    }

    private VBox buildTreningOcenaBox(Klijent k, Trening t, VBox container) {
        VBox box = new VBox(8);
        box.setStyle("-fx-background-color:#1A2744;-fx-background-radius:8;-fx-padding:12;");
        Label lbl = new Label("Oceni trening:");
        lbl.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;-fx-text-fill:#F1F5F9;-fx-font-size:13px;");

        HBox starsRow = new HBox(6);
        starsRow.setAlignment(Pos.CENTER_LEFT);
        final int[] sel = {0};
        Button[] btns = new Button[5];
        for (int i = 0; i < 5; i++) {
            final int stars = i + 1;
            Button b = new Button("★");
            b.setStyle("-fx-background-color:#253356;-fx-text-fill:#94A3B8;" +
                    "-fx-font-size:12px;-fx-cursor:hand;-fx-padding:5 12 5 12;-fx-background-radius:8;");
            b.setOnAction(ev -> {
                sel[0] = stars;
                for (int j = 0; j < 5; j++) {
                    boolean act = j < stars;
                    btns[j].setStyle("-fx-background-color:" + (act ? "#22C55E" : "#253356") +
                            ";-fx-text-fill:" + (act ? "#0F172A" : "#94A3B8") +
                            ";-fx-cursor:hand;-fx-padding:5 12 5 12;-fx-background-radius:8;-fx-font-size:18px;");
                }
            });
            btns[i] = b;
            starsRow.getChildren().add(b);
        }

        TextField komF = ViewUtils.styledTextField("Komentar (opcionalno)...");
        komF.setMaxWidth(Double.MAX_VALUE);

        Button saveBtn = ViewUtils.primaryButton("Sacuvaj ocenu");
        saveBtn.setMaxWidth(Region.USE_PREF_SIZE);
        saveBtn.setOnAction(e -> {
            if (sel[0] == 0) { ViewUtils.showAlert("Greška", "Izaberi ocenu!", Alert.AlertType.WARNING); return; }
            ocenaSvc.oceniTrening(k, t, sel[0], komF.getText().trim());
            ViewUtils.showAlert("Uspesno!", "Trening je ocenjen!", Alert.AlertType.INFORMATION);
            refreshTreninziList(container);
        });

        box.getChildren().addAll(lbl, starsRow, komF, saveBtn);
        return box;
    }

    // ── CHAT ─────────────────────────────────────────────────────────────────
    private ScrollPane buildChatPage() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(32));
        Label title = ViewUtils.titleLabel("Chat sa trenerom");

        if (!klijent.imaAktivnogTrenera()) {
            page.getChildren().addAll(title, ViewUtils.mutedLabel("Nemas aktivnog trenera."));
            return scrollWrap(page);
        }

        Trener t = klijent.getTrener();
        Label trenerLbl = new Label("Konverzacija sa: " + t.getPunoIme());
        trenerLbl.setStyle("-fx-font-family:'Inter';-fx-font-weight:bold;" +
                "-fx-text-fill:#22C55E;-fx-font-size:14px;");

        VBox chatBox = new VBox(10);
        chatBox.setStyle("-fx-background-color:#213060;-fx-background-radius:12;-fx-padding:16;");
        chatBox.setPrefHeight(400);
        ScrollPane chatScroll = new ScrollPane(chatBox);
        chatScroll.setFitToWidth(true);
        chatScroll.setPrefHeight(400);
        chatScroll.setStyle("-fx-background-color:transparent;-fx-border-color:transparent;");

        renderChat(chatBox, klijent, t);

        HBox inputRow = new HBox(8);
        TextField msgF = ViewUtils.styledTextField("Napisi poruku...");
        HBox.setHgrow(msgF, Priority.ALWAYS);
        Button sendBtn = ViewUtils.primaryButton("Pošalji");
        sendBtn.setMaxWidth(Region.USE_PREF_SIZE);
        inputRow.getChildren().addAll(msgF, sendBtn);

        sendBtn.setOnAction(e -> {
            if (msgF.getText().isBlank()) return;
            chatSvc.posaljiPoruku(klijent, t, msgF.getText().trim());
            msgF.clear();
            renderChat(chatBox, klijent, t);
        });
        msgF.setOnAction(e -> sendBtn.fire());

        page.getChildren().addAll(title, trenerLbl, chatScroll, inputRow);
        return scrollWrap(page);
    }

    private void renderChat(VBox chatBox, Korisnik ja, Korisnik drugi) {
        chatBox.getChildren().clear();
        var poruke = chatSvc.getPoruke(ja, drugi);
        if (poruke.isEmpty()) {
            chatBox.getChildren().add(ViewUtils.mutedLabel("Pošalji prvu poruku svom treneru!"));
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
                wrapper.setAlignment(Pos.CENTER_RIGHT);
            } else {
                msgLbl.setStyle("-fx-text-fill:#E2E8F0;-fx-font-family:'Inter';-fx-font-size:13px;");
                timeLbl.getStyleClass().add("msg-recv-time");
                bubble.setStyle("-fx-background-color:#2D3F6B;-fx-background-radius:16 16 16 4;-fx-padding:10 14;");
                wrapper.setAlignment(Pos.CENTER_LEFT);
            }
            bubble.getChildren().addAll(msgLbl, timeLbl);
            wrapper.getChildren().add(bubble);
            chatBox.getChildren().add(wrapper);
        }
    }

    // ── OCENE ────────────────────────────────────────────────────────────────
    private ScrollPane buildOcenePage() {
        VBox page = new VBox(24);
        page.setPadding(new Insets(32));
        Label title = ViewUtils.titleLabel("Moje ocene");

        if (klijent.imaAktivnogTrenera()) {
            Trener t = klijent.getTrener();
            boolean vecOcenjen = klijent.getOcene().stream()
                    .anyMatch(o -> o.getTrener() != null && o.getTrener().getId() == t.getId());

            VBox trenerOcenaCard = ViewUtils.card();
            Label tTitle = ViewUtils.sectionLabel("OCENI TRENERA — " + t.getPunoIme());

            if (!vecOcenjen) {
                final int[] sel = {0};
                HBox starsRow = new HBox(6);
                starsRow.setAlignment(Pos.CENTER_LEFT);
                Button[] btns = new Button[5];
                for (int i = 0; i < 5; i++) {
                    final int stars = i + 1;
                    Button b = new Button("★");
                    b.setStyle("-fx-background-color:#253356;-fx-text-fill:#94A3B8;" +
                            "-fx-font-size:13px;-fx-cursor:hand;-fx-padding:7 14 7 14;-fx-background-radius:8;");
                    b.setOnAction(ev -> {
                        sel[0] = stars;
                        for (int j = 0; j < 5; j++) {
                            boolean act = j < stars;
                            btns[j].setStyle("-fx-background-color:" + (act ? "#22C55E" : "#253356") +
                                    ";-fx-text-fill:" + (act ? "#0F172A" : "#94A3B8") +
                                    ";-fx-cursor:hand;-fx-padding:7 14 7 14;-fx-background-radius:8;-fx-font-size:20px;");
                        }
                    });
                    btns[i] = b; starsRow.getChildren().add(b);
                }
                TextField komF = ViewUtils.styledTextField("Komentar...");
                komF.setMaxWidth(Double.MAX_VALUE);
                Button saveBtn = ViewUtils.primaryButton("Oceni trenera");
                saveBtn.setMaxWidth(Region.USE_PREF_SIZE);
                saveBtn.setOnAction(e -> {
                    if (sel[0] == 0) { ViewUtils.showAlert("Greška", "Izaberi ocenu!", Alert.AlertType.WARNING); return; }
                    ocenaSvc.oceniTrenera(klijent, t, sel[0], komF.getText().trim());
                    ViewUtils.showAlert("Uspesno!", "Trener je ocenjen!", Alert.AlertType.INFORMATION);
                    showPage("ocene");
                });
                trenerOcenaCard.getChildren().addAll(tTitle, starsRow, komF, saveBtn);
            } else {
                Ocena o = klijent.getOcene().stream()
                        .filter(oc -> oc.getTrener() != null && oc.getTrener().getId() == t.getId())
                        .findFirst().orElse(null);
                if (o != null) {
                    Label oLbl = new Label("Tvoja ocena: " + "★".repeat(o.getVrednost()) + "☆".repeat(5 - o.getVrednost()));
                    oLbl.setStyle("-fx-font-size:24px;-fx-text-fill:#FDE047;");
                    trenerOcenaCard.getChildren().addAll(tTitle, oLbl);
                    if (!o.getKomentar().isBlank()) {
                        Label kLbl = ViewUtils.mutedLabel("\"" + o.getKomentar() + "\"");
                        trenerOcenaCard.getChildren().add(kLbl);
                    }
                }
            }
            page.getChildren().addAll(title, trenerOcenaCard);
        } else {
            page.getChildren().add(title);
        }

        Label histTitle = ViewUtils.sectionLabel("ISTORIJA OCENA");
        VBox oceneBox = new VBox(8);
        if (klijent.getOcene().isEmpty()) {
            oceneBox.getChildren().add(ViewUtils.mutedLabel("Jos nisi dao/la nijednu ocenu."));
        } else {
            for (Ocena o : klijent.getOcene()) {
                HBox row = new HBox(12);
                row.setAlignment(Pos.CENTER_LEFT);
                row.getStyleClass().add("card");
                row.setPadding(new Insets(12, 16, 12, 16));
                Label tipL = new Label(o.getTipOpis());
                tipL.setStyle("-fx-font-family:'Inter';-fx-text-fill:#E2E8F0;-fx-font-size:13px;");
                Region sp = ViewUtils.spacer();
                Label starsL = new Label("★".repeat(o.getVrednost()) + "☆".repeat(5 - o.getVrednost()));
                starsL.setStyle("-fx-font-size:16px;-fx-text-fill:#FDE047;");
                row.getChildren().addAll(tipL, sp, starsL);
                oceneBox.getChildren().add(row);
            }
        }
        page.getChildren().addAll(histTitle, oceneBox);
        return scrollWrap(page);
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private void openUrl(String url) {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE))
                Desktop.getDesktop().browse(new URI(url));
        } catch (Exception ex) {
            ViewUtils.showAlert("Greška", "Ne mogu da otvorim link.", Alert.AlertType.ERROR);
        }
    }

    private ScrollPane scrollWrap(VBox page) {
        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color:transparent;-fx-border-color:transparent;");
        return scroll;
    }
}
