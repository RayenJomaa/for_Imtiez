package eu.telecomsudparis.csc4102.pge;

import java.util.Objects;

public class Enfant {
    private final String prenom;
    private final String nom;
    private int points;

    public Enfant(final String prenom, final String nom) {
        if (prenom == null || prenom.isBlank() || nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le prénom et le nom ne peuvent pas être vides");
        }
        this.prenom = prenom;
        this.nom = nom;
        // On fait l'initialisation avec la valeur par défaut de la Façade
        this.points = PGE.getNBPointsMaxParEnfant();
        assert invariant();
    }

    public boolean invariant() {
        // L'enfant ne peut pas avoir un solde < 0
        return prenom != null && !prenom.isBlank() 
               && nom != null && !nom.isBlank() 
               && points >= 0;
    }

    // On redéfinit equals/hashCode car l'enfant sera dans une collection dans Famille
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Enfant)) return false;
        Enfant enfant = (Enfant) o;
        return Objects.equals(prenom, enfant.prenom) && Objects.equals(nom, enfant.nom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(prenom, nom);
    }

    @Override
    public String toString() {
        return prenom + " " + nom + " (" + points + " pts)";
    }
    
    public int getPoints() {
        return points;
    }

    public void debiterPoints(final int cout) {
        if (cout <= 0) {
            throw new IllegalArgumentException("cout doit être > 0");
        }
        if (points < cout) {
            throw new IllegalArgumentException("points insuffisants");
        }
        points -= cout;
        assert invariant();
    }
}