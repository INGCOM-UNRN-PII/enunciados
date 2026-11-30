package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemperaturaTest {

    @Test
    @DisplayName("Convierte correctamente entre Celsius, Kelvin y Fahrenheit")
    void conversiones() {
        Temperatura t = Temperatura.deCelsius(100.0);
        assertAll(
            () -> assertEquals(100.0, t.enCelsius(), 0.001),
            () -> assertEquals(373.15, t.enKelvin(), 0.001),
            () -> assertEquals(212.0, t.enFahrenheit(), 0.001)
        );
    }

    @Test
    @DisplayName("Acepta exactamente el cero absoluto y rechaza valores inferiores")
    void ceroAbsoluto() {
        Temperatura ceroK = Temperatura.deKelvin(0.0);
        assertEquals(-273.15, ceroK.enCelsius(), 0.001);
        assertThrows(IllegalArgumentException.class, () -> Temperatura.deKelvin(-0.1));
        assertThrows(IllegalArgumentException.class, () -> Temperatura.deCelsius(-273.16));
    }

    @Test
    @DisplayName("sumarCelsius devuelve nueva instancia sin mutar la original")
    void inmutabilidad() {
        Temperatura t1 = Temperatura.deCelsius(20.0);
        Temperatura t2 = t1.sumarCelsius(5.0);
        assertEquals(20.0, t1.enCelsius(), 0.001);
        assertEquals(25.0, t2.enCelsius(), 0.001);
    }

    @Test
    @DisplayName("equals y hashCode consideran iguales 0.0 y -0.0")
    void igualdadCero() {
        Temperatura a = Temperatura.deCelsius(0.0);
        Temperatura b = Temperatura.deFahrenheit(32.0);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }
}
