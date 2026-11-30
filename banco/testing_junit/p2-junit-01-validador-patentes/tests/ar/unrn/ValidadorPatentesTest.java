package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ValidadorPatentesTest {

    @ParameterizedTest
    @ValueSource(strings = {"ABC123", "abc-123", " ab 123 cd ", "AA123BB"})
    @DisplayName("Patentes válidas en distintos formatos son aceptadas")
    void patentesValidas(String patente) {
        assertTrue(ValidadorPatentes.esValida(patente));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "AB123", "ABCD123", "123ABC", "AÑ123BB", "AA-12-BB"})
    @DisplayName("Patentes inválidas, nulas o vacías son rechazadas")
    void patentesInvalidas(String patente) {
        assertFalse(ValidadorPatentes.esValida(patente));
    }

    @ParameterizedTest
    @CsvSource({
        "abc-123, ANTERIOR",
        "AA 123 BB, MERCOSUR"
    })
    @DisplayName("Identifica correctamente el tipo de patente")
    void identificaTipoPatente(String patente, String tipoEsperado) {
        assertEquals(tipoEsperado, ValidadorPatentes.tipoPatente(patente));
    }

    @Test
    @DisplayName("normalizar y tipoPatente lanzan excepción ante entradas inválidas")
    void lanzaExcepcionEnEntradasInvalidas() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> ValidadorPatentes.normalizar(null)),
            () -> assertThrows(IllegalArgumentException.class, () -> ValidadorPatentes.normalizar("   ")),
            () -> assertThrows(IllegalArgumentException.class, () -> ValidadorPatentes.tipoPatente("INVALIDA"))
        );
    }
}
