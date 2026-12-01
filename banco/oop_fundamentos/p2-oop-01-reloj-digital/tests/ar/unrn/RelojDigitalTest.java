package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RelojDigitalTest {
    @Test
    @DisplayName("Constructor por defecto inicia en medianoche")
    void constructorPorDefecto() {
        RelojDigital reloj = new RelojDigital();
        assertEquals("00:00:00", reloj.formatear());
    }

    @Test
    @DisplayName("Tick produce desborde completo de 23:59:59 a 00:00:00")
    void tickDesbordeMedianoche() {
        RelojDigital reloj = new RelojDigital(23, 59, 59);
        reloj.tick();
        assertEquals("00:00:00", reloj.formatear());
    }

    @Test
    @DisplayName("Adelantar minutos cruza de día correctamente")
    void adelantarMinutosCruzaDia() {
        RelojDigital reloj = new RelojDigital(22, 40, 15);
        reloj.adelantarMinutos(90);
        assertEquals("00:10:15", reloj.formatear());
    }

    @Test
    @DisplayName("Reiniciar vuelve a cero y rechaza parámetros inválidos")
    void reiniciarYValidaciones() {
        RelojDigital reloj = new RelojDigital(14, 30, 45);
        reloj.reiniciar();
        assertEquals("00:00:00", reloj.formatear());
        assertThrows(IllegalArgumentException.class, () -> new RelojDigital(24, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> reloj.adelantarMinutos(-1));
    }
}
