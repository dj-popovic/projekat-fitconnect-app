package com.trener.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Trening {
    private static int idCounter = 1;
    private int id;
    private String naziv;
    private String opis;
    private LocalDate datumDodele;
    private LocalDate datumOdradjivanja;
    private boolean odradjen;
    private List<StavkaTreninga> stavke = new ArrayList<>();

    public Trening(String naziv, String opis, LocalDate datumDodele) {
        this.id = idCounter++;
        this.naziv = naziv;
        this.opis = opis;
        this.datumDodele = datumDodele;
        this.odradjen = false;
    }

    public int getId() { return id; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }
    public LocalDate getDatumDodele() { return datumDodele; }
    public LocalDate getDatumOdradjivanja() { return datumOdradjivanja; }
    public void setDatumOdradjivanja(LocalDate d) { this.datumOdradjivanja = d; }
    public boolean isOdradjen() { return odradjen; }
    public void setOdradjen(boolean odradjen) { this.odradjen = odradjen; }
    public List<StavkaTreninga> getStavke() { return stavke; }

    public void dodajStavku(StavkaTreninga s) { stavke.add(s); }
    public void ukloniStavku(StavkaTreninga s) { stavke.remove(s); }

    @Override
    public String toString() { return naziv; }
}
