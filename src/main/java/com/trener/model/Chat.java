package com.trener.model;

import java.util.ArrayList;
import java.util.List;

public class Chat {
    private static int idCounter = 1;
    private int id;
    private Korisnik ucesnik1;
    private Korisnik ucesnik2;
    private List<Poruka> poruke = new ArrayList<>();

    public Chat(Korisnik ucesnik1, Korisnik ucesnik2) {
        this.id = idCounter++;
        this.ucesnik1 = ucesnik1;
        this.ucesnik2 = ucesnik2;
    }

    public int getId() { return id; }
    public Korisnik getUcesnik1() { return ucesnik1; }
    public Korisnik getUcesnik2() { return ucesnik2; }
    public List<Poruka> getPoruke() { return poruke; }

    public void dodajPoruku(Poruka p) { poruke.add(p); }

    public boolean ukljucujeKorisnika(Korisnik k) {
        return ucesnik1.getId() == k.getId() || ucesnik2.getId() == k.getId();
    }

    public Korisnik getDrugiUcesnik(Korisnik k) {
        return ucesnik1.getId() == k.getId() ? ucesnik2 : ucesnik1;
    }
}
