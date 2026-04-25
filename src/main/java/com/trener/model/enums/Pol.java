package com.trener.model.enums;

public enum Pol {
    MUSKI("Muški"),
    ZENSKI("Ženski");

    private final String naziv;

    Pol(String naziv) {
        this.naziv = naziv;
    }

    @Override
    public String toString() {
        return naziv;
    }
}
