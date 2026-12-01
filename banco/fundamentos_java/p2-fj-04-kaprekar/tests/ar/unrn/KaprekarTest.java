package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KaprekarTest {
    @Test
    @DisplayName("Calcula pasos hasta la constante 6174")
    void pasos6174() {
        assertEquals(0, Kaprekar.pasosKaprekar(6174));
        assertEquals(3, Kaprekar.pasosKaprekar(3524));
        assertEquals(5, Kaprekar.pasosKaprekar(1000));
    }

    @Test
    @DisplayName("Rechaza repdigits y valores fuera de rango en pasosKaprekar")
    void pasosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> Kaprekar.pasosKaprekar(1111));
        assertThrows(IllegalArgumentException.class, () -> Kaprekar.pasosKaprekar(9999));
        assertThrows(IllegalArgumentException.class, () -> Kaprekar.pasosKaprekar(0));
    }

    @Test
    @DisplayName("Identifica números de Kaprekar clásicos")
    void numerosKaprekar() {
        assertTrue(Kaprekar.esNumeroKaprekar(1));
        assertTrue(Kaprekar.esNumeroKaprekar(9));
        assertTrue(Kaprekar.esNumeroKaprekar(45));
        assertTrue(Kaprekar.esNumeroKaprekar(297));
        assertFalse(Kaprekar.esNumeroKaprekar(10));
    }

    @Test
    @DisplayName("Rechaza entradas no positivas en esNumeroKaprekar")
    void kaprekarInvalido() {
        assertThrows(IllegalArgumentException.class, () -> Kaprekar.esNumeroKaprekar(0));
        assertThrows(IllegalArgumentException.class, () -> Kaprekar.esNumeroKaprekar(-45));
    }
}
