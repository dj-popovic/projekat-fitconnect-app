package com.trener.model;

import java.time.LocalDate;

public class Ocena {
    private static int idCounter = 1;
    private int id;
    private int vrednost; // 1-5
    private String komentar;
    private LocalDate datum;

    // Tačno jedno od ova tri nije null
    private Trening trening;
    private Vezba vezba;
    private Trener trener;

    public Ocena(int vrednost, String komentar, Trening trening) {
        this.id = idCounter++;
        this.vrednost = vrednost;
        this.komentar = komentar;
        this.datum = LocalDate.now();
        this.trening = trening;
    }

    public Ocena(int vrednost, String komentar, Vezba vezba, boolean isVezba) {
        this.id = idCounter++;
        this.vrednost = vrednost;
        this.komentar = komentar;
        this.datum = LocalDate.now();
        this.vezba = vezba;
    }

    public Ocena(int vrednost, String komentar, Trener trener) {
        this.id = idCounter++;
        this.vrednost = vrednost;
        this.komentar = komentar;
        this.datum = LocalDate.now();
        this.trener = trener;
    }

    public int getId() { return id; }
    public int getVrednost() { return vrednost; }
    public void setVrednost(int vrednost) { this.vrednost = vrednost; }
    public String getKomentar() { return komentar; }
    public void setKomentar(String komentar) { this.komentar = komentar; }
    public LocalDate getDatum() { return datum; }
    public Trening getTrening() { return trening; }
    public Vezba getVezba() { return vezba; }
    public Trener getTrener() { return trener; }

    public String getTipOpis() {
        if (trening != null) return "Trening: " + trening.getNaziv();
        if (vezba != null) return "Vežba: " + vezba.getNaziv();
        if (trener != null) return "Trener: " + trener.getPunoIme();
        return "Nepoznato";
    }

    @Override
    public String toString() {
        return "★".repeat(vrednost) + " — " + getTipOpis();
    }
}
