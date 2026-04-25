package com.trener.model;

import java.time.LocalDateTime;

public class Poruka {
    private static int idCounter = 1;
    private int id;
    private String sadrzaj;
    private LocalDateTime datumSlanja;
    private Korisnik posiljalac;
    private Korisnik primalac;

    public Poruka(String sadrzaj, Korisnik posiljalac, Korisnik primalac) {
        this.id = idCounter++;
        this.sadrzaj = sadrzaj;
        this.posiljalac = posiljalac;
        this.primalac = primalac;
        this.datumSlanja = LocalDateTime.now();
    }

    public int getId() { return id; }
    public String getSadrzaj() { return sadrzaj; }
    public LocalDateTime getDatumSlanja() { return datumSlanja; }
    public Korisnik getPosiljalac() { return posiljalac; }
    public Korisnik getPrimalac() { return primalac; }

    @Override
    public String toString() {
        return "[" + datumSlanja.toLocalTime() + "] " + posiljalac.getPunoIme() + ": " + sadrzaj;
    }
}
