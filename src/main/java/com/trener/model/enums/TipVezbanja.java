package com.trener.model.enums;

public enum TipVezbanja {
    HOME("Kod kuće"),
    GYM("Teretana");

    private final String naziv;

    TipVezbanja(String naziv) {
        this.naziv = naziv;
    }

    @Override
    public String toString() {
        return naziv;
    }
}
