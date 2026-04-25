package com.trener.service;

import com.trener.model.*;
import com.trener.model.enums.Status;
import com.trener.repository.DataStore;

import java.util.List;
import java.util.stream.Collectors;

public class ZahtevService {
    private final DataStore store = DataStore.getInstance();

    public Zahtev posaljiZahtev(Klijent klijent, Trener trener) {
        // Provjeri da li već postoji aktivni zahtev ili trener
        if (klijent.imaAktivnogTrenera()) {
            throw new IllegalStateException("Već imaš aktivnog trenera!");
        }
        boolean vecPostoji = store.getZahtevi().stream()
                .anyMatch(z -> z.getKlijent().getId() == klijent.getId()
                        && z.getTrener().getId() == trener.getId()
                        && z.getStatus() == Status.NA_CEKANJU);
        if (vecPostoji) {
            throw new IllegalStateException("Zahtev je već poslat ovom treneru!");
        }
        Zahtev z = new Zahtev(klijent, trener);
        store.getZahtevi().add(z);
        klijent.dodajZahtev(z);
        trener.dodajZahtev(z);
        return z;
    }

    public void prihvatiZahtev(Zahtev zahtev) {
        zahtev.prihvati();
        Klijent klijent = zahtev.getKlijent();
        Trener trener = zahtev.getTrener();
        klijent.setTrener(trener);
        trener.dodajKlijenta(klijent);

        // Odbij sve ostale zahteve od ovog klijenta
        store.getZahtevi().stream()
                .filter(z -> z.getKlijent().getId() == klijent.getId()
                        && z.getStatus() == Status.NA_CEKANJU
                        && z.getId() != zahtev.getId())
                .forEach(Zahtev::odbij);
    }

    public void odbijZahtev(Zahtev zahtev) {
        zahtev.odbij();
    }

    public List<Zahtev> getZahteviZaTrenera(Trener trener) {
        return store.getZahtevi().stream()
                .filter(z -> z.getTrener().getId() == trener.getId())
                .collect(Collectors.toList());
    }

    public List<Zahtev> getCekajuciZahteviZaTrenera(Trener trener) {
        return store.getZahtevi().stream()
                .filter(z -> z.getTrener().getId() == trener.getId()
                        && z.getStatus() == Status.NA_CEKANJU)
                .collect(Collectors.toList());
    }
}
