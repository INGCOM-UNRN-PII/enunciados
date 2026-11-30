package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParTest {

    @Test
    @DisplayName("Crea e intercambia tipos correctamente")
    void creaEIntercambia() {
        Par<String, Integer> p = Par.de("edad", 25);
        Par<Integer, String> inv = p.intercambiar();
        assertEquals("edad", p.primero());
        assertEquals(25, p.segundo());
        assertEquals(25, inv.primero());
        assertEquals("edad", inv.segundo());
    }

    @Test
    @DisplayName("equals y hashCode comparan ambos componentes")
    void igualdad() {
        assertEquals(Par.de("a", 1), Par.de("a", 1));
        assertEquals(Par.de("a", 1).hashCode(), Par.de("a", 1).hashCode());
        assertNotEquals(Par.de("a", 1), Par.de("a", 2));
    }

    @Test
    @DisplayName("Rechaza elementos nulos")
    void rechazaNulos() {
        assertThrows(IllegalArgumentException.class, () -> Par.de(null, 1));
        assertThrows(IllegalArgumentException.class, () -> Par.de("a", null));
    }

    @Test
    @DisplayName("Intercambiar dos veces devuelve un Par igual al original")
    void dobleIntercambio() {
        Par<String, Double> p = Par.de("pi", 3.14);
        assertEquals(p, p.intercambiar().intercambiar());
    }
}
