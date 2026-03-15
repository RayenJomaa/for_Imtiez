// CHECKSTYLE:OFF
package eu.telecomsudparis.csc4102.pge.unitaires;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import eu.telecomsudparis.csc4102.pge.Cadeau;

class TestCadeau {

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("constructeur erreur id null or vide")
    void constructeurTest1(final String input) {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> new Cadeau(input, "desc", 10, 5));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("constructeur erreur description null or vide")
    void constructeurTest2(final String input) {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> new Cadeau("C1", input, 10, 5));
    }

    @Test
    @DisplayName("constructeur erreur stockMax <= 0")
    void constructeurTest3() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> new Cadeau("C1", "desc", 0, 5));
    }

    @Test
    @DisplayName("constructeur erreur points <= 0")
    void constructeurTest4() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> new Cadeau("C1", "desc", 10, 0));
    }

    @Test
    @DisplayName("constructeur ok")
    void constructeurTest5() {
        Cadeau c = new Cadeau("C1", "desc", 10, 5);
        Assertions.assertEquals("C1", c.getId());
        Assertions.assertEquals(0, c.getStockReserve());
        Assertions.assertEquals(10, c.getStockDisponible());
        Assertions.assertEquals(5, c.getNombrePoints());
    }

    @Test
    @DisplayName("reserver erreur quantite <= 0")
    void reserverTest1() {
        Cadeau c = new Cadeau("C1", "desc", 10, 5);
        Assertions.assertThrows(IllegalArgumentException.class, () -> c.reserver(0));
    }

    @Test
    @DisplayName("reserver erreur stock insuffisant")
    void reserverTest2() {
        Cadeau c = new Cadeau("C1", "desc", 2, 5);
        Assertions.assertThrows(IllegalArgumentException.class, () -> c.reserver(3));
    }

    @Test
    @DisplayName("reserver ok met a jour les stocks")
    void reserverTest3() {
        Cadeau c = new Cadeau("C1", "desc", 5, 5);
        c.reserver(2);
        Assertions.assertEquals(2, c.getStockReserve());
        Assertions.assertEquals(3, c.getStockDisponible());
    }
}