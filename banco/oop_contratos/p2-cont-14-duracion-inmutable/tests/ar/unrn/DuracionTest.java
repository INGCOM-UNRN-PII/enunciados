package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DuracionTest {
    @Test
    @DisplayName("Fábricas equivalentes y formateo")
    void fabricasYFormateo() {
        Duracion d1 = Duracion.deMinutos(90);
        Duracion d2 = Duracion.deHMS(1, 30, 0);
        assertEquals(d1, d2);
        assertEquals("01:30:00", d1.formatear());
    }

    @Test
    @DisplayName("Operaciones aritméticas retornan nuevas instancias")
    void aritmeticaInmutable() {
        Duracion a = Duracion.deSegundos(45);
        Duracion b = Duracion.deSegundos(30);
        assertEquals(75, a.sumar(b).totalSegundos());
        assertEquals(15, a.restar(b).totalSegundos());
        assertEquals(135, a.escalar(3).totalSegundos());
        assertEquals(45, a.totalSegundos());
    }

    @Test
    @DisplayName("Comparación ordena por segundos")
    void comparacion() {
        assertTrue(Duracion.deMinutos(2).compareTo(Duracion.deSegundos(90)) > 0);
        assertEquals(0, Duracion.deMinutos(1).compareTo(Duracion.deSegundos(60)));
    }

    @Test
    @DisplayName("Rechaza duraciones negativas")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> Duracion.deSegundos(-1));
        assertThrows(IllegalArgumentException.class, () -> Duracion.deSegundos(10).restar(Duracion.deSegundos(20)));
        assertThrows(IllegalArgumentException.class, () -> Duracion.deSegundos(10).escalar(-2));
    }
}
