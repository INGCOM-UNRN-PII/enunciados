package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorSemverTest {
    @Test
    @DisplayName("Valida versiones correctas e incorrectas")
    void validacionBasica() {
        assertTrue(ValidadorSemver.esValida("1.2.3"));
        assertTrue(ValidadorSemver.esValida("0.0.1-alpha.1"));
        assertFalse(ValidadorSemver.esValida("01.2.3"));
        assertFalse(ValidadorSemver.esValida("1.2"));
        assertFalse(ValidadorSemver.esValida(null));
    }

    @Test
    @DisplayName("Compara versiones con y sin prerelease")
    void comparacion() {
        assertTrue(ValidadorSemver.comparar("1.2.0", "1.1.9") > 0);
        assertTrue(ValidadorSemver.comparar("1.0.0-rc1", "1.0.0") < 0);
        assertEquals(0, ValidadorSemver.comparar("2.1.0", "2.1.0"));
    }

    @Test
    @DisplayName("Verifica compatibilidad mayor > 0 y mayor == 0")
    void compatibilidad() {
        assertTrue(ValidadorSemver.esCompatible("1.2.0", "1.9.5"));
        assertFalse(ValidadorSemver.esCompatible("1.2.0", "2.0.0"));
        assertTrue(ValidadorSemver.esCompatible("0.2.1", "0.2.8"));
        assertFalse(ValidadorSemver.esCompatible("0.2.1", "0.3.0"));
    }

    @Test
    @DisplayName("Lanza excepción ante versiones inválidas")
    void entradaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> ValidadorSemver.comparar("1.2", "1.2.0"));
        assertThrows(IllegalArgumentException.class, () -> ValidadorSemver.esCompatible(null, "1.0.0"));
    }
}
