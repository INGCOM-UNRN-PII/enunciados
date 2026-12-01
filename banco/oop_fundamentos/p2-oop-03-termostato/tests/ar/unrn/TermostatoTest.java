package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TermostatoTest {
    @Test
    @DisplayName("Apagado no solicita calefacción ni refrigeración")
    void apagadoNoActua() {
        Termostato t = new Termostato(10.0, 18.0, 26.0);
        assertFalse(t.estaEncendido());
        assertFalse(t.necesitaCalefaccion());
        assertFalse(t.necesitaRefrigeracion());
    }

    @Test
    @DisplayName("Encendido activa calefacción o refrigeración según histéresis")
    void encendidoConHisteresis() {
        Termostato t = new Termostato(22.0, 18.0, 26.0);
        t.encender();
        t.fijarObjetivo(22.0);
        t.actualizarTemperaturaAmbiente(21.6);
        assertFalse(t.necesitaCalefaccion());
        t.actualizarTemperaturaAmbiente(21.4);
        assertTrue(t.necesitaCalefaccion());
        t.actualizarTemperaturaAmbiente(23.0);
        assertTrue(t.necesitaRefrigeracion());
    }

    @Test
    @DisplayName("Apagar detiene las señales activas")
    void apagarDetiene() {
        Termostato t = new Termostato(15.0, 18.0, 26.0);
        t.encender();
        assertTrue(t.necesitaCalefaccion());
        t.apagar();
        assertFalse(t.necesitaCalefaccion());
    }

    @Test
    @DisplayName("Rechaza rangos inválidos y objetivos fuera de límite")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new Termostato(20, 25, 20));
        Termostato t = new Termostato(20, 16, 28);
        assertThrows(IllegalArgumentException.class, () -> t.fijarObjetivo(15.9));
        assertThrows(IllegalArgumentException.class, () -> t.fijarObjetivo(28.1));
    }
}
