package com.trener.model.enums;

public enum Status {
    NA_CEKANJU("Na čekanju"),
    PRIHVACEN("Prihvaćen"),
    ODBIJEN("Odbijen");

    private final String naziv;

    Status(String naziv) {
        this.naziv = naziv;
    }

    @Override
    public String toString() {
        return naziv;
    }
}
