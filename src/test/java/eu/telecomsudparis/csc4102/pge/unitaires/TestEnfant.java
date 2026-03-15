//CHECKSTYLE:OFF
package eu.telecomsudparis.csc4102.pge.unitaires;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import eu.telecomsudparis.csc4102.pge.Enfant;
import eu.telecomsudparis.csc4102.pge.PGE;


class TestEnfant {

 @BeforeEach
 void setUp() {
     // Initialisation
     new PGE(50); 
 }

 @ParameterizedTest
 @NullAndEmptySource
 @DisplayName("constructeur erreur prenom null ou vide")
 void testConstructeurPrenomInvalide(String input) {
     Assertions.assertThrows(IllegalArgumentException.class, () -> new Enfant(input, "Sinini"));
 }

 @ParameterizedTest
 @NullAndEmptySource
 @DisplayName("constructeur erreur nom null ou vide")
 void testConstructeurNomInvalide(String input) {
     Assertions.assertThrows(IllegalArgumentException.class, () -> new Enfant("Emmanuel", input));
 }

 @Test
 @DisplayName("initialisation points ok")
 void testPointsInitiaux() {
     Enfant e = new Enfant("Emmanuel", "Sinini");
     Assertions.assertEquals(50, e.getPoints());
 }

 @Test
 @DisplayName("debiter points ok")
 void testDebiterPointsOk() {
     Enfant e = new Enfant("Emmanuel", "Sinini");
     e.debiterPoints(20);
     Assertions.assertEquals(30, e.getPoints());
 }

 @Test
 @DisplayName("debiter points erreur montant <= 0")
 void testDebiterPointsInvalide() {
     Enfant e = new Enfant("Emmanuel", "Sinini");
     Assertions.assertThrows(IllegalArgumentException.class, () -> e.debiterPoints(0));
 }

 @Test
 @DisplayName("debiter points erreur solde insuffisant")
 void testDebiterPointsInsuffisants() {
     Enfant e = new Enfant("Emmanuel", "Sinini");
     // Tentative de débiter 60 points alors qu'il n'en a que 50
     Assertions.assertThrows(IllegalArgumentException.class, () -> e.debiterPoints(60));
 }
}