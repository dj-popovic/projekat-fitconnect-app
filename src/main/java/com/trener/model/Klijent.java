package com.trener.model;

import com.trener.model.enums.Pol;
import com.trener.model.enums.TipVezbanja;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Klijent extends Korisnik {
    private double visina;
    private double masa;
    private String obimi;
    private String zdravstveniProblemi;
    private int brojTreningaNedeljno;
    private TipVezbanja tipVezbanja;

    private Trener trener;
    private List<Zahtev> zahtevi = new ArrayList<>();
    private List<Trening> treninzi = new ArrayList<>();
    private List<Ocena> ocene = new ArrayList<>();
    private List<Rekvizit> rekviziti = new ArrayList<>();

    public Klijent(String korisnickoIme, String lozinka, String ime, String prezime,
                   LocalDate datumRodjenja, Pol pol, double visina, double masa,
                   String obimi, String zdravstveniProblemi,
                   int brojTreningaNedeljno, TipVezbanja tipVezbanja) {
        super(korisnickoIme, lozinka, ime, prezime, datumRodjenja, pol);
        this.visina = visina;
        this.masa = masa;
        this.obimi = obimi;
        this.zdravstveniProblemi = zdravstveniProblemi;
        this.brojTreningaNedeljno = brojTreningaNedeljno;
        this.tipVezbanja = tipVezbanja;
    }

    public double getVisina() { return visina; }
    public void setVisina(double visina) { this.visina = visina; }
    public double getMasa() { return masa; }
    public void setMasa(double masa) { this.masa = masa; }
    public String getObimi() { return obimi; }
    public void setObimi(String obimi) { this.obimi = obimi; }
    public String getZdravstveniProblemi() { return zdravstveniProblemi; }
    public void setZdravstveniProblemi(String z) { this.zdravstveniProblemi = z; }
    public int getBrojTreningaNedeljno() { return brojTreningaNedeljno; }
    public void setBrojTreningaNedeljno(int b) { this.brojTreningaNedeljno = b; }
    public TipVezbanja getTipVezbanja() { return tipVezbanja; }
    public void setTipVezbanja(TipVezbanja t) { this.tipVezbanja = t; }

    public Trener getTrener() { return trener; }
    public void setTrener(Trener trener) { this.trener = trener; }
    public List<Zahtev> getZahtevi() { return zahtevi; }
    public List<Trening> getTreninzi() { return treninzi; }
    public List<Ocena> getOcene() { return ocene; }
    public List<Rekvizit> getRekviziti() { return rekviziti; }

    public void dodajZahtev(Zahtev z) { zahtevi.add(z); }
    public void dodajTrening(Trening t) { treninzi.add(t); }
    public void dodajOcenu(Ocena o) { ocene.add(o); }
    public void dodajRekvizit(Rekvizit r) { rekviziti.add(r); }
    public void ukloniRekvizit(Rekvizit r) { rekviziti.remove(r); }

    public boolean imaAktivnogTrenera() {
        return trener != null;
    }
}
