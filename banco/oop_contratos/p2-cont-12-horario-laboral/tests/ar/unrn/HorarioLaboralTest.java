package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalTime;
import static org.junit.jupiter.api.Assertions.*;

class HorarioLaboralTest {
    @Test
    @DisplayName("Calcula duración e inclusión en intervalo semiabierto")
    void duracionEInclusion() {
        HorarioLaboral maniana = new HorarioLaboral(LocalTime.of(8, 0), LocalTime.of(12, 30));
        assertEquals(270, maniana.duracionMinutos());
        assertTrue(maniana.incluye(LocalTime.of(8, 0)));
        assertTrue(maniana.incluye(LocalTime.of(11, 59)));
        assertFalse(maniana.incluye(LocalTime.of(12, 30)));
    }

    @Test
    @DisplayName("Detecta superposición pero no si son adyacentes")
    void superposicion() {
        HorarioLaboral h1 = new HorarioLaboral(LocalTime.of(9, 0), LocalTime.of(13, 0));
        HorarioLaboral h2 = new HorarioLaboral(LocalTime.of(13, 0), LocalTime.of(17, 0));
        HorarioLaboral h3 = new HorarioLaboral(LocalTime.of(12, 0), LocalTime.of(15, 0));
        assertFalse(h1.seSuperpone(h2));
        assertTrue(h1.seSuperpone(h3));
    }

    @Test
    @DisplayName("Rechaza horarios invertidos, iguales o nulos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new HorarioLaboral(LocalTime.of(10, 0), LocalTime.of(10, 0)));
        assertThrows(IllegalArgumentException.class, () -> new HorarioLaboral(LocalTime.of(14, 0), LocalTime.of(12, 0)));
        assertThrows(IllegalArgumentException.class, () -> new HorarioLaboral(null, LocalTime.of(12, 0)));
    }

    @Test
    @DisplayName("Igualdad por valor")
    void igualdad() {
        HorarioLaboral a = new HorarioLaboral(LocalTime.of(9, 0), LocalTime.of(18, 0));
        HorarioLaboral b = new HorarioLaboral(LocalTime.of(9, 0), LocalTime.of(18, 0));
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }
}
