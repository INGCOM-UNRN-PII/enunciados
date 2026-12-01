package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OperacionesBitsTest {
    @Test
    @DisplayName("Cuenta bits en uno incluyendo negativos")
    void cuentaBits() {
        assertEquals(0, OperacionesBits.contarBitsEnUno(0));
        assertEquals(3, OperacionesBits.contarBitsEnUno(0b1011));
        assertEquals(32, OperacionesBits.contarBitsEnUno(-1));
    }

    @Test
    @DisplayName("Detecta potencias de dos positivas")
    void potenciaDeDos() {
        assertTrue(OperacionesBits.esPotenciaDeDos(1));
        assertTrue(OperacionesBits.esPotenciaDeDos(64));
        assertFalse(OperacionesBits.esPotenciaDeDos(0));
        assertFalse(OperacionesBits.esPotenciaDeDos(-4));
        assertFalse(OperacionesBits.esPotenciaDeDos(12));
    }

    @Test
    @DisplayName("Calcula distancia de Hamming entre enteros")
    void distanciaHamming() {
        assertEquals(2, OperacionesBits.distanciaHamming(1, 4));
        assertEquals(0, OperacionesBits.distanciaHamming(42, 42));
    }

    @Test
    @DisplayName("Distancia de Hamming con enteros negativos")
    void hammingNegativos() {
        assertEquals(32, OperacionesBits.distanciaHamming(0, -1));
    }
}
