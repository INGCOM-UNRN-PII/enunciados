package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ConversorUnidadesTest {

    private final ConversorUnidades conv = new ConversorUnidades();

    @ParameterizedTest(name = "{0} C -> {1} K, {2} F")
    @CsvSource({
            "-273.15, 0.0, -459.67",
            "0.0, 273.15, 32.0",
            "100.0, 373.15, 212.0"
    })
    @DisplayName("Convierte temperaturas conocidas incluyendo cero absoluto")
    void temperaturas(double c, double kEsperado, double fEsperado) {
        assertEquals(kEsperado, conv.celsiusAKelvin(c), 1e-4);
        assertEquals(fEsperado, conv.celsiusAFahrenheit(c), 1e-4);
        assertEquals(c, conv.kelvinACelsius(kEsperado), 1e-4);
    }

    @ParameterizedTest
    @CsvSource({"0.0, 0.0", "10.0, 6.21371", "100.0, 62.1371"})
    @DisplayName("Convierte kilómetros a millas")
    void distancias(double km, double millasEsperadas) {
        assertEquals(millasEsperadas, conv.kilometrosAMillas(km), 1e-4);
    }

    @Test
    @DisplayName("Rechaza valores físicamente imposibles")
    void valoresImposibles() {
        assertThrows(IllegalArgumentException.class, () -> conv.celsiusAKelvin(-273.16));
        assertThrows(IllegalArgumentException.class, () -> conv.celsiusAFahrenheit(-300));
        assertThrows(IllegalArgumentException.class, () -> conv.kelvinACelsius(-0.01));
        assertThrows(IllegalArgumentException.class, () -> conv.kilometrosAMillas(-1.0));
    }
}
