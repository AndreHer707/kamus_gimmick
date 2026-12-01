package com.kamus.utils;

public enum Language {
    INDONESIAN("Indonesia -> Inggris"),
    ENGLISH("Inggris -> Indonesia");

    private final String label;

    Language(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
