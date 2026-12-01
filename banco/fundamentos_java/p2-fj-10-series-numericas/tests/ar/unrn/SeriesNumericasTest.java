package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SeriesNumericasTest {
    @Test
    @DisplayName("Calcula suma armónica para n pequeños")
    void armonica() {
        assertEquals(1.0, SeriesNumericas.sumaArmonica(1), 1e-9);
        assertEquals(1.0 + 0.5 + 1.0 / 3.0, SeriesNumericas.sumaArmonica(3), 1e-9);
    }

    @Test
    @DisplayName("Aproxima Pi con serie de Leibniz")
    void leibniz() {
        assertEquals(4.0, SeriesNumericas.aproximarPiLeibniz(1), 1e-9);
        assertEquals(4.0 * (1.0 - 1.0 / 3.0), SeriesNumericas.aproximarPiLeibniz(2), 1e-9);
        assertEquals(Math.PI, SeriesNumericas.aproximarPiLeibniz(10_000), 1e-3);
    }

    @Test
    @DisplayName("La suma armónica crece monótonamente")
    void monotoniaArmonica() {
        assertTrue(SeriesNumericas.sumaArmonica(10) > SeriesNumericas.sumaArmonica(5));
    }

    @Test
    @DisplayName("Rechaza entradas no positivas")
    void entradasInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> SeriesNumericas.sumaArmonica(0));
        assertThrows(IllegalArgumentException.class, () -> SeriesNumericas.aproximarPiLeibniz(-1));
    }
}
