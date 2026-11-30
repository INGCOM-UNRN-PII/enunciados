package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class RangoFechasTest {

    @Test
    @DisplayName("Rango de un solo día tiene 1 día total y contiene esa fecha")
    void rangoUnDia() {
        LocalDate hoy = LocalDate.of(2026, 4, 10);
        RangoFechas r = new RangoFechas(hoy, hoy);
        assertAll(
            () -> assertEquals(1, r.diasTotales()),
            () -> assertTrue(r.contiene(hoy)),
            () -> assertFalse(r.contiene(hoy.plusDays(1)))
        );
    }

    @Test
    @DisplayName("Detecta solapamiento incluyendo coincidencia en un único día extremo")
    void detectaSolapamiento() {
        RangoFechas r1 = new RangoFechas(LocalDate.of(2026, 4, 1), LocalDate.of(2026, 4, 10));
        RangoFechas r2 = new RangoFechas(LocalDate.of(2026, 4, 10), LocalDate.of(2026, 4, 15));
        RangoFechas r3 = new RangoFechas(LocalDate.of(2026, 4, 11), LocalDate.of(2026, 4, 15));

        assertTrue(r1.seSolapaCon(r2));
        assertFalse(r1.seSolapaCon(r3));
    }

    @Test
    @DisplayName("extenderHasta devuelve nuevo rango sin mutar el original")
    void extenderInmutable() {
        RangoFechas r1 = new RangoFechas(LocalDate.of(2026, 4, 1), LocalDate.of(2026, 4, 5));
        RangoFechas r2 = r1.extenderHasta(LocalDate.of(2026, 4, 8));
        assertEquals(5, r1.diasTotales());
        assertEquals(8, r2.diasTotales());
    }

    @Test
    @DisplayName("Rechaza rango invertido y extensión hacia atrás")
    void rechazaInvarianteViolado() {
        LocalDate d1 = LocalDate.of(2026, 4, 10);
        LocalDate d2 = LocalDate.of(2026, 4, 5);
        assertThrows(IllegalArgumentException.class, () -> new RangoFechas(d1, d2));

        RangoFechas valido = new RangoFechas(d2, d1);
        assertThrows(IllegalArgumentException.class, () -> valido.extenderHasta(LocalDate.of(2026, 4, 9)));
    }
}
