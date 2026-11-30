package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class RangoFechasTest {
    @Test
    @DisplayName("Verifica pertenencia incluyendo extremos")
    void contiene() {
        RangoFechas r = new RangoFechas(LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 5));
        assertTrue(r.contiene(LocalDate.of(2026, 3, 1)));
        assertTrue(r.contiene(LocalDate.of(2026, 3, 3)));
        assertTrue(r.contiene(LocalDate.of(2026, 3, 5)));
        assertFalse(r.contiene(LocalDate.of(2026, 3, 6)));
    }

    @Test
    @DisplayName("Calcula días inclusivos")
    void diasInclusivos() {
        RangoFechas unDia = new RangoFechas(LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 1));
        assertEquals(1, unDia.diasInclusivos());
        RangoFechas cinco = new RangoFechas(LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 5));
        assertEquals(5, cinco.diasInclusivos());
    }

    @Test
    @DisplayName("Lanza RangoInvalidoException si inicio > fin o hay nulos")
    void rangoInvalido() {
        assertThrows(RangoInvalidoException.class,
            () -> new RangoFechas(LocalDate.of(2026, 3, 10), LocalDate.of(2026, 3, 1)));
        assertThrows(RangoInvalidoException.class,
            () -> new RangoFechas(null, LocalDate.of(2026, 3, 1)));
    }

    @Test
    @DisplayName("contiene rechaza fecha nula")
    void fechaNula() {
        RangoFechas r = new RangoFechas(LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 5));
        assertThrows(IllegalArgumentException.class, () -> r.contiene(null));
    }
}
