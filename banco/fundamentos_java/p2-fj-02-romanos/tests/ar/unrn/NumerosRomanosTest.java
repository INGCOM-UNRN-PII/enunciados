package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumerosRomanosTest {
    @Test
    @DisplayName("Convierte casos simples y compuestos")
    void casosSimples() {
        assertEquals("I", NumerosRomanos.aRomano(1));
        assertEquals("LVIII", NumerosRomanos.aRomano(58));
    }

    @Test
    @DisplayName("Usa notación sustractiva correctamente")
    void notacionSustractiva() {
        assertEquals("IV", NumerosRomanos.aRomano(4));
        assertEquals("IX", NumerosRomanos.aRomano(9));
        assertEquals("MCMXCIV", NumerosRomanos.aRomano(1994));
    }

    @Test
    @DisplayName("Convierte el límite superior 3999")
    void limiteSuperior() {
        assertEquals("MMMCMXCIX", NumerosRomanos.aRomano(3999));
    }

    @Test
    @DisplayName("Rechaza números fuera de [1, 3999]")
    void fueraDeRango() {
        assertThrows(IllegalArgumentException.class, () -> NumerosRomanos.aRomano(0));
        assertThrows(IllegalArgumentException.class, () -> NumerosRomanos.aRomano(4000));
    }
}
