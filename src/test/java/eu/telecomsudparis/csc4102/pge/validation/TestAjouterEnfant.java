// CHECKSTYLE:OFF
package eu.telecomsudparis.csc4102.pge.validation;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import eu.telecomsudparis.csc4102.pge.PGE;
import eu.telecomsudparis.csc4102.util.OperationImpossible;

class TestAjouterEnfant {
    private PGE facade;

    @BeforeEach
    void setUp() throws OperationImpossible {
        // Initialisation avec 50 points par enfant
        facade = new PGE(50); 
        // On crée une famille test pour pouvoir y ajouter des enfants
        facade.ajouterUneFamille("F01", "Famille Sinini");
    }

    @AfterEach
    void tearDown() {
        facade = null;
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("ajouter enfant erreur id famille null or vide")
    void ajouterEnfantTest1(final String input) {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUnEnfantAFamille(input, "Emmanuel", "Sinini"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("ajouter enfant erreur prenom null or vide")
    void ajouterEnfantTest2(final String input) {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUnEnfantAFamille("F01", input, "Sinini"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("ajouter enfant erreur nom null or vide")
    void ajouterEnfantTest3(final String input) {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUnEnfantAFamille("F01", "Emmanuel", input));
    }

    @Test
    @DisplayName("ajouter enfant erreur famille inexistante")
    void ajouterEnfantTest4() {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUnEnfantAFamille("F_INCONNUE", "Emmanuel", "Sinini"));
    }

    @Test
    @DisplayName("ajouter enfant ok puis erreur deja existant dans cette famille")
    void ajouterEnfantTest6Puis5() throws OperationImpossible {
        facade.ajouterUnEnfantAFamille("F01", "Emmanuel", "Sinini");
        
        // Tentative de doublon
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUnEnfantAFamille("F01", "Emmanuel", "Sinini"));
    }
}