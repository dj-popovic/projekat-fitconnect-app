package com.trener.model;

import com.trener.model.enums.Status;
import java.time.LocalDate;

public class Zahtev {
    private static int idCounter = 1;
    private int id;
    private LocalDate datumSlanja;
    private LocalDate odgovorDatum;
    private Status status;
    private Klijent klijent;
    private Trener trener;

    public Zahtev(Klijent klijent, Trener trener) {
        this.id = idCounter++;
        this.klijent = klijent;
        this.trener = trener;
        this.datumSlanja = LocalDate.now();
        this.status = Status.NA_CEKANJU;
    }

    public int getId() { return id; }
    public LocalDate getDatumSlanja() { return datumSlanja; }
    public LocalDate getOdgovorDatum() { return odgovorDatum; }
    public Status getStatus() { return status; }
    public Klijent getKlijent() { return klijent; }
    public Trener getTrener() { return trener; }

    public void prihvati() {
        this.status = Status.PRIHVACEN;
        this.odgovorDatum = LocalDate.now();
    }

    public void odbij() {
        this.status = Status.ODBIJEN;
        this.odgovorDatum = LocalDate.now();
    }

    @Override
    public String toString() {
        return "Zahtev od " + klijent.getPunoIme() + " — " + status;
    }
}
