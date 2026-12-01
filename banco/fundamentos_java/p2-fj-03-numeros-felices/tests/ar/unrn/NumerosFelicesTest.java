package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumerosFelicesTest {
    @Test
    @DisplayName("Identifica números felices conocidos")
    void felicesConocidos() {
        assertTrue(NumerosFelices.esFeliz(1));
        assertTrue(NumerosFelices.esFeliz(7));
        assertTrue(NumerosFelices.esFeliz(19));
        assertTrue(NumerosFelices.esFeliz(100));
    }

    @Test
    @DisplayName("Identifica números infelices")
    void infelices() {
        assertFalse(NumerosFelices.esFeliz(2));
        assertFalse(NumerosFelices.esFeliz(4));
        assertFalse(NumerosFelices.esFeliz(20));
    }

    @Test
    @DisplayName("Encuentra el siguiente número feliz")
    void siguienteFeliz() {
        assertEquals(7, NumerosFelices.siguienteFeliz(7));
        assertEquals(10, NumerosFelices.siguienteFeliz(8));
        assertEquals(19, NumerosFelices.siguienteFeliz(14));
    }

    @Test
    @DisplayName("Rechaza entradas no positivas")
    void entradasInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> NumerosFelices.esFeliz(0));
        assertThrows(IllegalArgumentException.class, () -> NumerosFelices.siguienteFeliz(-3));
    }
}
