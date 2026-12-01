package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConversorBaseTest {
    @Test
    @DisplayName("Convierte enteros positivos y cero a distintas bases")
    void aBasePositivos() {
        assertEquals("0", ConversorBase.aBase(0, 16));
        assertEquals("101010", ConversorBase.aBase(42, 2));
        assertEquals("FF", ConversorBase.aBase(255, 16));
        assertEquals("Z", ConversorBase.aBase(35, 36));
    }

    @Test
    @DisplayName("Soporta números negativos")
    void negativos() {
        assertEquals("-FF", ConversorBase.aBase(-255, 16));
        assertEquals(-255, ConversorBase.desdeBase("-ff", 16));
    }

    @Test
    @DisplayName("Convierte desde cadena con espacios y minúsculas")
    void desdeBaseNormal() {
        assertEquals(42, ConversorBase.desdeBase(" 101010 ", 2));
        assertEquals(255, ConversorBase.desdeBase("ff", 16));
    }

    @Test
    @DisplayName("Rechaza bases y dígitos inválidos")
    void invalidos() {
        assertThrows(IllegalArgumentException.class, () -> ConversorBase.aBase(10, 1));
        assertThrows(IllegalArgumentException.class, () -> ConversorBase.aBase(10, 37));
        assertThrows(IllegalArgumentException.class, () -> ConversorBase.desdeBase("128", 8));
        assertThrows(IllegalArgumentException.class, () -> ConversorBase.desdeBase("-", 10));
    }
}
