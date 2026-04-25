package com.trener.model;

public class Rekvizit {
    private static int idCounter = 1;
    private int id;
    private String naziv;

    public Rekvizit(String naziv) {
        this.id = idCounter++;
        this.naziv = naziv;
    }

    public int getId() { return id; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    @Override
    public String toString() { return naziv; }
}
