package com.trener.service;

import com.trener.model.*;
import com.trener.repository.DataStore;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class TreningService {
    private final DataStore store = DataStore.getInstance();

    public Vezba kreirajVezbu(Trener trener, String naziv, String napomena, String videoLink,
                               Sprava sprava, Rekvizit rekvizit) {
        Vezba v = new Vezba(naziv, napomena, videoLink);
        if (sprava != null) v.setSprava(sprava);
        if (rekvizit != null) v.setRekvizit(rekvizit);
        trener.dodajVezbu(v);
        return v;
    }

    public void obrisiVezbu(Trener trener, Vezba vezba) {
        trener.getVezbe().remove(vezba);
    }

    public Trening kreirajTrening(Trener trener, Klijent klijent, String naziv, String opis,
                                   List<StavkaTreninga> stavke) {
        Trening t = new Trening(naziv, opis, LocalDate.now());
        for (StavkaTreninga s : stavke) {
            t.dodajStavku(s);
        }
        store.getTreninzi().add(t);
        klijent.dodajTrening(t);
        return t;
    }

    public StavkaTreninga kreirajStavku(Vezba vezba, int ponavljanja, int serije, int vreme) {
        return new StavkaTreninga(vezba, ponavljanja, serije, vreme);
    }

    public void oznaciTreningKaoOdradjen(Trening trening) {
        trening.setOdradjen(true);
        trening.setDatumOdradjivanja(LocalDate.now());
    }

    public List<Trening> getTreninziZaKlijenta(Klijent klijent) {
        return klijent.getTreninzi();
    }

    public List<Trening> getNeodradjeniTreninziZaKlijenta(Klijent klijent) {
        return klijent.getTreninzi().stream()
                .filter(t -> !t.isOdradjen())
                .collect(Collectors.toList());
    }

    public List<Trening> getOdradjeniTreninziZaKlijenta(Klijent klijent) {
        return klijent.getTreninzi().stream()
                .filter(Trening::isOdradjen)
                .collect(Collectors.toList());
    }
}
