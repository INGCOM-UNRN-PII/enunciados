package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CollatzTest {
    @Test
    @DisplayName("Caso base n = 1")
    void casoBase() {
        assertEquals(0, Collatz.pasosHastaUno(1));
        assertEquals(1L, Collatz.maximoEnSecuencia(1));
    }

    @Test
    @DisplayName("Calcula pasos y máximo para n = 6 y n = 27")
    void casosConocidos() {
        assertEquals(8, Collatz.pasosHastaUno(6));
        assertEquals(16L, Collatz.maximoEnSecuencia(6));
        assertEquals(111, Collatz.pasosHastaUno(27));
        assertEquals(9232L, Collatz.maximoEnSecuencia(27));
    }

    @Test
    @DisplayName("Potencia de dos solo desciende")
    void potenciaDeDos() {
        assertEquals(4, Collatz.pasosHastaUno(16));
        assertEquals(16L, Collatz.maximoEnSecuencia(16));
    }

    @Test
    @DisplayName("Rechaza números no positivos")
    void entradaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> Collatz.pasosHastaUno(0));
        assertThrows(IllegalArgumentException.class, () -> Collatz.maximoEnSecuencia(-5));
    }
}
