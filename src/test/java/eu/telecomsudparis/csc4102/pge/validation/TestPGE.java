package eu.telecomsudparis.csc4102.pge.validation;
import eu.telecomsudparis.csc4102.pge.PGE;
import eu.telecomsudparis.csc4102.util.OperationImpossible;

public class TestPGE {
    public static void main(String[] args) {
        try {
            //on initialise la facade
            PGE monSysteme = new PGE(50);
            
            monSysteme.ajouterUneFamille("F01", "Famille Sinini");
            System.out.println("Famille ajoutée avec succès.");

            // On teste maintenant le cas d'utilisation: Ajouter un enfant
            monSysteme.ajouterUnEnfantAFamille("F01", "Emmanuel", "Sinini");
            System.out.println("Enfant ajouté avec succès !");

            // On liste pour verifier
            System.out.println("État du système : " + monSysteme.listerLesFamilles());
            
            monSysteme.ajouterUnCadeau("C01", "Voiture RC", 3, 10);
            System.out.println("Cadeau ajouté.");

            monSysteme.ajouterUneReservation("C01", "F01", "Emmanuel", "Sinini", 2);
            System.out.println("Réservation ajoutée.");

        } catch (OperationImpossible e) {
            System.err.println("Erreur métier : " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erreur inattendue : " + e.getMessage());
        }
    }
}