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

class TestAjouterReservation {
    private PGE facade;

    @BeforeEach
    void setUp() throws OperationImpossible {
        facade = new PGE(50);
        facade.ajouterUneFamille("F01", "Famille Sinini");
        facade.ajouterUnEnfantAFamille("F01", "Emmanuel", "Sinini");
        facade.ajouterUnCadeau("C01", "Voiture RC", 3, 10);
    }

    @AfterEach
    void tearDown() {
        facade = null;
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("ajouter reservation erreur id cadeau null or vide")
    void ajouterReservationTest1(final String input) {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUneReservation(input, "F01", "Emmanuel", "Sinini", 1));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("ajouter reservation erreur id famille null or vide")
    void ajouterReservationTest2(final String input) {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUneReservation("C01", input, "Emmanuel", "Sinini", 1));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("ajouter reservation erreur prenom null or vide")
    void ajouterReservationTest3(final String input) {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUneReservation("C01", "F01", input, "Sinini", 1));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("ajouter reservation erreur nom null or vide")
    void ajouterReservationTest4(final String input) {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUneReservation("C01", "F01", "Emmanuel", input, 1));
    }

    @Test
    @DisplayName("ajouter reservation erreur quantite <= 0")
    void ajouterReservationTest5() {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUneReservation("C01", "F01", "Emmanuel", "Sinini", 0));
    }

    @Test
    @DisplayName("ajouter reservation ok puis erreur deja existante")
    void ajouterReservationTest6Puis7() throws OperationImpossible {
        facade.ajouterUneReservation("C01", "F01", "Emmanuel", "Sinini", 2);
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUneReservation("C01", "F01", "Emmanuel", "Sinini", 1));
    }

    @Test
    @DisplayName("ajouter reservation erreur stock insuffisant")
    void ajouterReservationTest8() {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUneReservation("C01", "F01", "Emmanuel", "Sinini", 4));
    }

    @Test
    @DisplayName("ajouter reservation erreur points insuffisants")
    void ajouterReservationTest9() throws OperationImpossible {
        // cadeau coûte 10 points, facade a 50 points max par enfant.
        // Une quantite 6 coûte 60 points -> doit échouer (même si stock suffisant).
        facade.ajouterUnCadeau("C02", "Drone", 10, 10);
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUneReservation("C02", "F01", "Emmanuel", "Sinini", 6));
    }
}