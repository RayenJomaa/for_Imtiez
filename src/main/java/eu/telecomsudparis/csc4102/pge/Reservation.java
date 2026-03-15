package eu.telecomsudparis.csc4102.pge;

import java.util.Objects;

public class Reservation {
    private final Enfant enfant;
    private final Cadeau cadeau;
    private final int quantite;

    public Reservation(final Enfant enfant, final Cadeau cadeau, final int quantite) {
        if (enfant == null || cadeau == null) {
            throw new IllegalArgumentException("enfant et cadeau ne peuvent pas être null");
        }
        if (quantite <= 0) {
            throw new IllegalArgumentException("quantite doit être > 0");
        }
        this.enfant = enfant;
        this.cadeau = cadeau;
        this.quantite = quantite;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reservation)) return false;
        Reservation that = (Reservation) o;
        return Objects.equals(enfant, that.enfant) && Objects.equals(cadeau, that.cadeau);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enfant, cadeau);
    }
    
    @Override
    public String toString() {
        return "Reservation[" + enfant + " -> " + cadeau.getId() + " x" + quantite + "]";
    }
}