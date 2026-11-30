package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ConversorRomanosTest {

    @ParameterizedTest
    @CsvSource({
        "1, I",
        "4, IV",
        "9, IX",
        "40, XL",
        "90, XC",
        "400, CD",
        "900, CM",
        "1994, MCMXCIV",
        "3999, MMMCMXCIX"
    })
    @DisplayName("Convierte bidireccionalmente casos clave y notación sustractiva")
    void conversionBidireccional(int arabigo, String romano) {
        assertEquals(romano, ConversorRomanos.aRomano(arabigo));
        assertEquals(arabigo, ConversorRomanos.aArabigo(romano));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, 4000})
    @DisplayName("aRomano rechaza valores fuera del rango [1, 3999]")
    void rechazaFueraDeRango(int n) {
        assertThrows(IllegalArgumentException.class, () -> ConversorRomanos.aRomano(n));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "IIII", "VV", "IC", "ABC", "MMMM"})
    @DisplayName("aArabigo rechaza formas no canónicas e inválidas")
    void rechazaRomanosInvalidos(String s) {
        assertThrows(IllegalArgumentException.class, () -> ConversorRomanos.aArabigo(s));
    }

    @Test
    @DisplayName("aArabigo rechaza null")
    void rechazaNull() {
        assertThrows(IllegalArgumentException.class, () -> ConversorRomanos.aArabigo(null));
    }
}
