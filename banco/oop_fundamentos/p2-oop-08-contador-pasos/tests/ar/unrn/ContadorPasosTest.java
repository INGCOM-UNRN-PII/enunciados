package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContadorPasosTest {
    @Test
    @DisplayName("Registra pasos y calcula distancia")
    void pasosYDistancia() {
        ContadorPasos cp = new ContadorPasos(5000, 0.75);
        cp.registrarPasos(2000);
        cp.registrarPasos(1000);
        assertEquals(3000, cp.pasosHoy());
        assertEquals(2250.0, cp.distanciaRecorridaMetros(), 0.001);
        assertFalse(cp.cumplioMeta());
    }

    @Test
    @DisplayName("Racha aumenta al cumplir meta y se corta al fallar")
    void rachaDiaria() {
        ContadorPasos cp = new ContadorPasos(1000, 0.7);
        cp.registrarPasos(1200);
        cp.cerrarDia();
        assertEquals(1, cp.rachaDias());
        assertEquals(0, cp.pasosHoy());

        cp.registrarPasos(1000);
        cp.cerrarDia();
        assertEquals(2, cp.rachaDias());

        cp.registrarPasos(500);
        cp.cerrarDia();
        assertEquals(0, cp.rachaDias());
    }

    @Test
    @DisplayName("Valida constructor")
    void validaConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new ContadorPasos(0, 0.7));
        assertThrows(IllegalArgumentException.class, () -> new ContadorPasos(1000, -0.5));
    }

    @Test
    @DisplayName("Rechaza pasos no positivos")
    void rechazaPasosInvalidos() {
        ContadorPasos cp = new ContadorPasos(1000, 0.7);
        assertThrows(IllegalArgumentException.class, () -> cp.registrarPasos(0));
        assertThrows(IllegalArgumentException.class, () -> cp.registrarPasos(-10));
    }
}
