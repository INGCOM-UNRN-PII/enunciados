package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FormateadorReporteCliTest {
    @Test
    @DisplayName("Genera barras de progreso en distintos porcentajes")
    void barras() {
        assertEquals("[####------] 40%", FormateadorReporteCli.barraProgreso(4, 10, 10));
        assertEquals("[##########] 100%", FormateadorReporteCli.barraProgreso(5, 5, 10));
        assertEquals("[-----] 0%", FormateadorReporteCli.barraProgreso(0, 8, 5));
    }

    @Test
    @DisplayName("Formatea duraciones en ms, s y m/s")
    void duraciones() {
        assertEquals("0ms", FormateadorReporteCli.formatearDuracion(0));
        assertEquals("450ms", FormateadorReporteCli.formatearDuracion(450));
        assertEquals("1.5s", FormateadorReporteCli.formatearDuracion(1500));
        assertEquals("2m 5s", FormateadorReporteCli.formatearDuracion(125_000));
    }

    @Test
    @DisplayName("Rechaza parámetros inválidos en barra de progreso")
    void barraInvalida() {
        assertThrows(IllegalArgumentException.class, () -> FormateadorReporteCli.barraProgreso(-1, 10, 10));
        assertThrows(IllegalArgumentException.class, () -> FormateadorReporteCli.barraProgreso(11, 10, 10));
        assertThrows(IllegalArgumentException.class, () -> FormateadorReporteCli.barraProgreso(1, 0, 10));
        assertThrows(IllegalArgumentException.class, () -> FormateadorReporteCli.barraProgreso(1, 10, 0));
    }

    @Test
    @DisplayName("Rechaza duración negativa")
    void duracionNegativa() {
        assertThrows(IllegalArgumentException.class, () -> FormateadorReporteCli.formatearDuracion(-10));
    }
}
