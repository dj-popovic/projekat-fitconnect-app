package com.trener.service;

import com.trener.model.*;
import com.trener.repository.DataStore;

import java.util.List;
import java.util.stream.Collectors;

public class ChatService {
    private final DataStore store = DataStore.getInstance();

    public Poruka posaljiPoruku(Korisnik posiljalac, Korisnik primalac, String sadrzaj) {
        if (sadrzaj == null || sadrzaj.isBlank()) throw new IllegalArgumentException("Poruka ne može biti prazna!");
        Chat chat = store.pronadjiIliKreirajChat(posiljalac, primalac);
        Poruka p = new Poruka(sadrzaj, posiljalac, primalac);
        chat.dodajPoruku(p);
        return p;
    }

    public List<Poruka> getPoruke(Korisnik u1, Korisnik u2) {
        Chat chat = store.pronadjiIliKreirajChat(u1, u2);
        return chat.getPoruke();
    }

    public List<Chat> getChatoviZaKorisnika(Korisnik korisnik) {
        return store.getChatovi().stream()
                .filter(c -> c.ukljucujeKorisnika(korisnik))
                .collect(Collectors.toList());
    }
}
