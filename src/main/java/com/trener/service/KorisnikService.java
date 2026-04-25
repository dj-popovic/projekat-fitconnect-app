package com.trener.service;

import com.trener.model.*;
import com.trener.model.enums.Pol;
import com.trener.model.enums.TipVezbanja;
import com.trener.repository.DataStore;

import java.time.LocalDate;

public class KorisnikService {
    private final DataStore store = DataStore.getInstance();

    public Object prijava(String korisnickoIme, String lozinka) {
        // Provjeri admin
        Admin admin = store.getAdmin();
        if (admin.getKorisnickoIme().equals(korisnickoIme) && admin.getLozinka().equals(lozinka)) {
            store.setTrenutniKorisnik(admin);
            return admin;
        }
        // Provjeri trenere
        for (Trener t : store.getTreneri()) {
            if (t.getKorisnickoIme().equals(korisnickoIme) && t.getLozinka().equals(lozinka)) {
                store.setTrenutniKorisnik(t);
                return t;
            }
        }
        // Provjeri klijente
        for (Klijent k : store.getKlijenti()) {
            if (k.getKorisnickoIme().equals(korisnickoIme) && k.getLozinka().equals(lozinka)) {
                store.setTrenutniKorisnik(k);
                return k;
            }
        }
        return null;
    }

    public void odjava() {
        store.setTrenutniKorisnik(null);
    }

    public Klijent registrujKlijenta(String korisnickoIme, String lozinka, String ime, String prezime,
                                      LocalDate datumRodjenja, Pol pol, double visina, double masa,
                                      String obimi, String zdravstveniProblemi,
                                      int brojTreningaNedeljno, TipVezbanja tipVezbanja) {
        if (store.korisnickoImePostoji(korisnickoIme)) {
            throw new IllegalArgumentException("Korisničko ime već postoji!");
        }
        Klijent k = new Klijent(korisnickoIme, lozinka, ime, prezime, datumRodjenja, pol,
                visina, masa, obimi, zdravstveniProblemi, brojTreningaNedeljno, tipVezbanja);
        store.getKlijenti().add(k);
        return k;
    }

    public Trener registrujTrenera(String korisnickoIme, String lozinka, String ime, String prezime,
                                    LocalDate datumRodjenja, Pol pol,
                                    String specijalnost, String biografija) {
        if (store.korisnickoImePostoji(korisnickoIme)) {
            throw new IllegalArgumentException("Korisničko ime već postoji!");
        }
        Trener t = new Trener(korisnickoIme, lozinka, ime, prezime, datumRodjenja, pol,
                specijalnost, biografija);
        store.getTreneri().add(t);
        return t;
    }
}
