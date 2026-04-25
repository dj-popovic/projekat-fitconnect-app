package com.trener.model;

import com.trener.model.enums.Pol;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Trener extends Korisnik {
    private String specijalnost;
    private String biografija;
    private double prosecnaOcena;

    private List<Vezba> vezbe = new ArrayList<>();
    private List<Zahtev> zahtevi = new ArrayList<>();
    private List<Klijent> klijenti = new ArrayList<>();

    public Trener(String korisnickoIme, String lozinka, String ime, String prezime,
                  LocalDate datumRodjenja, Pol pol, String specijalnost, String biografija) {
        super(korisnickoIme, lozinka, ime, prezime, datumRodjenja, pol);
        this.specijalnost = specijalnost;
        this.biografija = biografija;
        this.prosecnaOcena = 0.0;
    }

    public String getSpecijalnost() { return specijalnost; }
    public void setSpecijalnost(String specijalnost) { this.specijalnost = specijalnost; }
    public String getBiografija() { return biografija; }
    public void setBiografija(String biografija) { this.biografija = biografija; }
    public double getProsecnaOcena() { return prosecnaOcena; }
    public void setProsecnaOcena(double prosecnaOcena) { this.prosecnaOcena = prosecnaOcena; }

    public List<Vezba> getVezbe() { return vezbe; }
    public List<Zahtev> getZahtevi() { return zahtevi; }
    public List<Klijent> getKlijenti() { return klijenti; }

    public void dodajVezbu(Vezba v) { vezbe.add(v); }
    public void dodajZahtev(Zahtev z) { zahtevi.add(z); }
    public void dodajKlijenta(Klijent k) { klijenti.add(k); }
    public void ukloniKlijenta(Klijent k) { klijenti.remove(k); }

    public void izracunajProsecnuOcenu(List<Ocena> ocene) {
        List<Ocena> oceneTrenera = ocene.stream()
                .filter(o -> o.getTrener() != null && o.getTrener().getId() == this.getId())
                .toList();
        if (oceneTrenera.isEmpty()) {
            this.prosecnaOcena = 0.0;
        } else {
            this.prosecnaOcena = oceneTrenera.stream()
                    .mapToInt(Ocena::getVrednost)
                    .average()
                    .orElse(0.0);
        }
    }

    @Override
    public String toString() {
        return getPunoIme() + " - " + specijalnost +
                (prosecnaOcena > 0 ? String.format(" (★ %.1f)", prosecnaOcena) : "");
    }
}
