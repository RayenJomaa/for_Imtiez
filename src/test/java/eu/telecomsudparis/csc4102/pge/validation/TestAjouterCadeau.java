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

class TestAjouterCadeau {
    private PGE facade;

    @BeforeEach
    void setUp() {
        facade = new PGE(10);
    }

    @AfterEach
    void tearDown() {
        facade = null;
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("ajouter un cadeau erreur id null or vide")
    void ajouterUnCadeauTest1(final String input) {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUnCadeau(input, "desc", 10, 5));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("ajouter un cadeau erreur description null or vide")
    void ajouterUnCadeauTest2(final String input) {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUnCadeau("C1", input, 10, 5));
    }

    @Test
    @DisplayName("ajouter un cadeau erreur stockMax <= 0")
    void ajouterUnCadeauTest3() {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUnCadeau("C1", "desc", 0, 5));
    }

    @Test
    @DisplayName("ajouter un cadeau erreur points <= 0")
    void ajouterUnCadeauTest4() {
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUnCadeau("C1", "desc", 10, 0));
    }

    @Test
    @DisplayName("add cadeau ok puis erreur existe deja")
    void ajouterUnCadeauTest5Puis6() throws OperationImpossible {
        facade.ajouterUnCadeau("C1", "desc", 10, 5);
        Assertions.assertThrows(OperationImpossible.class,
                () -> facade.ajouterUnCadeau("C1", "desc", 10, 5));
    }
}