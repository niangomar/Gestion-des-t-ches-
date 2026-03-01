package com.unchk.model;

/**
 * Enumération des statuts possibles d'une tâche.
 */
public enum StatutTache {

    EN_COURS("En cours"),
    TERMINE("Terminé");

    private final String libelle;

    StatutTache(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
