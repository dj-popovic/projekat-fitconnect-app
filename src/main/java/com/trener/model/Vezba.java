package com.trener.model;

public class Vezba {
    private static int idCounter = 1;
    private int id;
    private String naziv;
    private String napomena;
    private String videoLink;
    private Rekvizit rekvizit;
    private Sprava sprava;

    public Vezba(String naziv, String napomena, String videoLink) {
        this.id = idCounter++;
        this.naziv = naziv;
        this.napomena = napomena;
        this.videoLink = videoLink;
    }

    public int getId() { return id; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    public String getNapomena() { return napomena; }
    public void setNapomena(String napomena) { this.napomena = napomena; }
    public String getVideoLink() { return videoLink; }
    public void setVideoLink(String videoLink) { this.videoLink = videoLink; }
    public Rekvizit getRekvizit() { return rekvizit; }
    public void setRekvizit(Rekvizit rekvizit) { this.rekvizit = rekvizit; }
    public Sprava getSprava() { return sprava; }
    public void setSprava(Sprava sprava) { this.sprava = sprava; }

    @Override
    public String toString() { return naziv; }
}
