package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CronometroFormatoTest {
    @Test
    @DisplayName("Formatea milisegundos menores a 1 segundo")
    void milisegundos() {
        assertEquals("0ms", CronometroFormato.formatearDuracionMs(0));
        assertEquals("999ms", CronometroFormato.formatearDuracionMs(999));
    }

    @Test
    @DisplayName("Formatea segundos con dos decimales")
    void segundos() {
        assertEquals("1.50s", CronometroFormato.formatearDuracionMs(1500));
        assertEquals("10.05s", CronometroFormato.formatearDuracionMs(10050));
    }

    @Test
    @DisplayName("Formatea minutos y segundos")
    void minutosYSegundos() {
        assertEquals("1m 5s", CronometroFormato.formatearDuracionMs(65000));
        assertEquals("2m 0s", CronometroFormato.formatearDuracionMs(120000));
    }

    @Test
    @DisplayName("Rechaza valores negativos")
    void negativo() {
        assertThrows(IllegalArgumentException.class, () -> CronometroFormato.formatearDuracionMs(-1));
    }
}
