package com.trener.model;

import java.util.ArrayList;
import java.util.List;

public class Admin {
    private String korisnickoIme;
    private String lozinka;
    private List<Izvestaj> izvestaji = new ArrayList<>();

    public Admin(String korisnickoIme, String lozinka) {
        this.korisnickoIme = korisnickoIme;
        this.lozinka = lozinka;
    }

    public String getKorisnickoIme() { return korisnickoIme; }
    public String getLozinka() { return lozinka; }
    public List<Izvestaj> getIzvestaji() { return izvestaji; }
    public void dodajIzvestaj(Izvestaj i) { izvestaji.add(i); }
}
