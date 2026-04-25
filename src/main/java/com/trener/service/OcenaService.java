package com.trener.service;

import com.trener.model.*;
import com.trener.repository.DataStore;

public class OcenaService {
    private final DataStore store = DataStore.getInstance();

    public Ocena oceniTrening(Klijent klijent, Trening trening, int vrednost, String komentar) {
        if (vrednost < 1 || vrednost > 5) throw new IllegalArgumentException("Ocena mora biti između 1 i 5!");
        if (!trening.isOdradjen()) throw new IllegalStateException("Trening mora biti označen kao odrađen pre ocenjivanja!");
        Ocena o = new Ocena(vrednost, komentar, trening);
        store.getOcene().add(o);
        klijent.dodajOcenu(o);
        return o;
    }

    public Ocena oceniVezbu(Klijent klijent, Vezba vezba, int vrednost, String komentar) {
        if (vrednost < 1 || vrednost > 5) throw new IllegalArgumentException("Ocena mora biti između 1 i 5!");
        Ocena o = new Ocena(vrednost, komentar, vezba, true);
        store.getOcene().add(o);
        klijent.dodajOcenu(o);
        return o;
    }

    public Ocena oceniTrenera(Klijent klijent, Trener trener, int vrednost, String komentar) {
        if (vrednost < 1 || vrednost > 5) throw new IllegalArgumentException("Ocena mora biti između 1 i 5!");
        Ocena o = new Ocena(vrednost, komentar, trener);
        store.getOcene().add(o);
        klijent.dodajOcenu(o);
        // Ažuriraj prosečnu ocenu trenera
        trener.izracunajProsecnuOcenu(store.getOcene());
        return o;
    }

    public double getProsecnaOcenaTreninga(Trening trening) {
        return store.getOcene().stream()
                .filter(o -> o.getTrening() != null && o.getTrening().getId() == trening.getId())
                .mapToInt(Ocena::getVrednost)
                .average().orElse(0.0);
    }
}
