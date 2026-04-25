package com.trener.model;

public class StavkaTreninga {
    private static int idCounter = 1;
    private int id;
    private Vezba vezba;
    private int brojPonavljanja;
    private int brojSerija;
    private int vreme; // u minutima

    public StavkaTreninga(Vezba vezba, int brojPonavljanja, int brojSerija, int vreme) {
        this.id = idCounter++;
        this.vezba = vezba;
        this.brojPonavljanja = brojPonavljanja;
        this.brojSerija = brojSerija;
        this.vreme = vreme;
    }

    public int getId() { return id; }
    public Vezba getVezba() { return vezba; }
    public void setVezba(Vezba vezba) { this.vezba = vezba; }
    public int getBrojPonavljanja() { return brojPonavljanja; }
    public void setBrojPonavljanja(int b) { this.brojPonavljanja = b; }
    public int getBrojSerija() { return brojSerija; }
    public void setBrojSerija(int b) { this.brojSerija = b; }
    public int getVreme() { return vreme; }
    public void setVreme(int vreme) { this.vreme = vreme; }

    @Override
    public String toString() {
        return vezba.getNaziv() + " — " + brojSerija + "x" + brojPonavljanja + " (" + vreme + " min)";
    }
}
