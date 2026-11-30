package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConstantesAppTest {
    @Test
    @DisplayName("Calcula peso en Tierra correctamente")
    void pesoEnTierra() {
        assertEquals(98.0665, ConstantesApp.pesoEnTierra(10.0), 1e-6);
        assertEquals(0.0, ConstantesApp.pesoEnTierra(0.0), 1e-6);
    }

    @Test
    @DisplayName("Convierte Celsius a Kelvin")
    void celsiusAKelvin() {
        assertEquals(273.15, ConstantesApp.celsiusAKelvin(0.0), 1e-6);
        assertEquals(0.0, ConstantesApp.celsiusAKelvin(-273.15), 1e-6);
    }

    @Test
    @DisplayName("Rechaza masa negativa")
    void masaNegativa() {
        assertThrows(IllegalArgumentException.class, () -> ConstantesApp.pesoEnTierra(-0.1));
    }

    @Test
    @DisplayName("Rechaza temperatura menor al cero absoluto")
    void temperaturaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> ConstantesApp.celsiusAKelvin(-274.0));
    }
}
