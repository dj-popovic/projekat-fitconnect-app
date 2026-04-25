package com.trener.service;

import com.trener.model.*;
import com.trener.repository.DataStore;

import java.util.List;

public class AdminService {
    private final DataStore store = DataStore.getInstance();

    public Sprava dodajSpravu(String naziv) {
        if (naziv == null || naziv.isBlank()) throw new IllegalArgumentException("Naziv sprave ne može biti prazan!");
        Sprava s = new Sprava(naziv);
        store.getSprave().add(s);
        return s;
    }

    public void izmeniSpravu(Sprava sprava, String noviNaziv) {
        sprava.setNaziv(noviNaziv);
    }

    public void obrisiSpravu(Sprava sprava) {
        store.getSprave().remove(sprava);
    }

    public Rekvizit dodajRekvizit(String naziv) {
        if (naziv == null || naziv.isBlank()) throw new IllegalArgumentException("Naziv rekvizita ne može biti prazan!");
        Rekvizit r = new Rekvizit(naziv);
        store.getRekviziti().add(r);
        return r;
    }

    public void izmeniRekvizit(Rekvizit rekvizit, String noviNaziv) {
        rekvizit.setNaziv(noviNaziv);
    }

    public void obrisiRekvizit(Rekvizit rekvizit) {
        store.getRekviziti().remove(rekvizit);
    }

    public List<Trener> getTreneriSortiraniPoOceni() {
        return store.getTreneriSortiraniPoOceni();
    }

    public Izvestaj generisiIzvestaj(String tip, String period, double zarada) {
        Izvestaj i = new Izvestaj(tip, period, zarada);
        store.getIzvestaji().add(i);
        store.getAdmin().dodajIzvestaj(i);
        return i;
    }
}
