package eu.telecomsudparis.csc4102.pge;

import java.util.Objects;

public class Cadeau {
    private final String id;
    private final String description;
    private final int stockMax;
    //private final int nombrePoints;
    private final int coutPoints;
    private int stockReserve;

    public Cadeau(final String id, final String description, final int stockMax, final int coutPoints) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id cadeau ne peut pas être null ou vide");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description ne peut pas être null ou vide");
        }
        if (stockMax <= 0) {
            throw new IllegalArgumentException("stockMax doit être > 0");
        }
        if (coutPoints <= 0) {
            throw new IllegalArgumentException("nombrePoints doit être > 0");
        }
        this.id = id;
        this.description = description;
        this.stockMax = stockMax;
        this.coutPoints = coutPoints;
        this.stockReserve = 0;
        assert invariant();
    }

    public boolean invariant() {
        return id != null && !id.isBlank()
                && description != null && !description.isBlank()
                && coutPoints > 0
                && stockMax > 0
                && stockReserve >= 0
                && stockReserve <= stockMax;
    }

    public String getId() { return id; }
    public int getNombrePoints() { return coutPoints; }
    public int getStockMax() { return stockMax; }
    public int getStockReserve() { return stockReserve; }
    public int getStockDisponible() { return stockMax - stockReserve; }

    /** Réserver une quantité */
    public void reserver(final int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("quantite doit être > 0");
        }
        if (quantite > getStockDisponible()) {
            throw new IllegalArgumentException("stock insuffisant");
        }
        stockReserve += quantite;
        assert invariant();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cadeau)) return false;
        Cadeau cadeau = (Cadeau) o;
        return Objects.equals(id, cadeau.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Cadeau[id=" + id + ", desc=" + description
                + ", points=" + coutPoints
                + ", stockMax=" + stockMax
                + ", reserve=" + stockReserve
                + ", dispo=" + getStockDisponible() + "]";
    }
}