package com.trener.model;

public class Izvestaj {
    private static int idCounter = 1;
    private int id;
    private String tip; // mesecni, kvartalni, godisnji
    private String period;
    private double ukupnaZarada;

    public Izvestaj(String tip, String period, double ukupnaZarada) {
        this.id = idCounter++;
        this.tip = tip;
        this.period = period;
        this.ukupnaZarada = ukupnaZarada;
    }

    public int getId() { return id; }
    public String getTip() { return tip; }
    public void setTip(String tip) { this.tip = tip; }
    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }
    public double getUkupnaZarada() { return ukupnaZarada; }
    public void setUkupnaZarada(double ukupnaZarada) { this.ukupnaZarada = ukupnaZarada; }

    @Override
    public String toString() {
        return tip + " — " + period + " — " + String.format("%.2f RSD", ukupnaZarada);
    }
}
