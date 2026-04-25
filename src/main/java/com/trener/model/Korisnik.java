package com.trener.model;

import com.trener.model.enums.Pol;
import java.time.LocalDate;

public abstract class Korisnik {
    private static int idCounter = 1;

    private int id;
    private String korisnickoIme;
    private String lozinka;
    private String ime;
    private String prezime;
    private LocalDate datumRodjenja;
    private Pol pol;

    public Korisnik(String korisnickoIme, String lozinka, String ime, String prezime,
                    LocalDate datumRodjenja, Pol pol) {
        this.id = idCounter++;
        this.korisnickoIme = korisnickoIme;
        this.lozinka = lozinka;
        this.ime = ime;
        this.prezime = prezime;
        this.datumRodjenja = datumRodjenja;
        this.pol = pol;
    }

    public int getId() { return id; }
    public String getKorisnickoIme() { return korisnickoIme; }
    public void setKorisnickoIme(String korisnickoIme) { this.korisnickoIme = korisnickoIme; }
    public String getLozinka() { return lozinka; }
    public void setLozinka(String lozinka) { this.lozinka = lozinka; }
    public String getIme() { return ime; }
    public void setIme(String ime) { this.ime = ime; }
    public String getPrezime() { return prezime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }
    public LocalDate getDatumRodjenja() { return datumRodjenja; }
    public void setDatumRodjenja(LocalDate datumRodjenja) { this.datumRodjenja = datumRodjenja; }
    public Pol getPol() { return pol; }
    public void setPol(Pol pol) { this.pol = pol; }

    public String getPunoIme() {
        return ime + " " + prezime;
    }

    @Override
    public String toString() {
        return getPunoIme() + " (" + korisnickoIme + ")";
    }
}
