package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalendarioGregorianoTest {
    @Test
    @DisplayName("Evalúa años bisiestos y seculares")
    void bisiestos() {
        assertTrue(CalendarioGregoriano.esBisiesto(2024));
        assertTrue(CalendarioGregoriano.esBisiesto(2000));
        assertFalse(CalendarioGregoriano.esBisiesto(1900));
        assertFalse(CalendarioGregoriano.esBisiesto(2023));
    }

    @Test
    @DisplayName("Calcula días del mes y valida fechas")
    void diasYValidez() {
        assertEquals(29, CalendarioGregoriano.diasDelMes(2, 2024));
        assertEquals(28, CalendarioGregoriano.diasDelMes(2, 2023));
        assertTrue(CalendarioGregoriano.esFechaValida(29, 2, 2024));
        assertFalse(CalendarioGregoriano.esFechaValida(29, 2, 2023));
        assertFalse(CalendarioGregoriano.esFechaValida(31, 4, 2024));
    }

    @Test
    @DisplayName("Calcula día ordinal del año")
    void diaDelAnio() {
        assertEquals(1, CalendarioGregoriano.diaDelAnio(1, 1, 2024));
        assertEquals(61, CalendarioGregoriano.diaDelAnio(1, 3, 2024));
        assertEquals(60, CalendarioGregoriano.diaDelAnio(1, 3, 2023));
        assertEquals(366, CalendarioGregoriano.diaDelAnio(31, 12, 2024));
    }

    @Test
    @DisplayName("Rechaza años no positivos o fechas inválidas")
    void invalidos() {
        assertThrows(IllegalArgumentException.class, () -> CalendarioGregoriano.esBisiesto(0));
        assertThrows(IllegalArgumentException.class, () -> CalendarioGregoriano.diasDelMes(13, 2024));
        assertThrows(IllegalArgumentException.class, () -> CalendarioGregoriano.diaDelAnio(31, 2, 2024));
    }
}
