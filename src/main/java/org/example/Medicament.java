package org.example;

public class Medicament {
    private String nom;
    private String dosage;

    public Medicament(String nom, String dosage) {
        this.nom = nom;
        this.dosage = dosage;
    }

    public String getNom() { return nom; }
    public String getDosage() { return dosage; }
    @Override
    public String toString() {
        return nom + " - " + dosage;
    }
}