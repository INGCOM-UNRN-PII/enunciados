package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CafeteraTest {
    @Test
    @DisplayName("Sirve espresso y lungo descontando recursos")
    void servirCafes() {
        Cafetera c = new Cafetera(500, 100);
        c.cargarAgua(300);
        c.cargarGranos(50);
        c.servirEspresso();
        c.servirLungo();
        assertEquals(130, c.aguaDisponibleMl());
        assertEquals(25, c.granosDisponiblesG());
        assertEquals(2, c.tazasServidas());
    }

    @Test
    @DisplayName("Si falta un recurso no consume el otro")
    void atomicidadAlServir() {
        Cafetera c = new Cafetera(500, 100);
        c.cargarAgua(200);
        c.cargarGranos(5);
        assertThrows(IllegalStateException.class, c::servirEspresso);
        assertEquals(200, c.aguaDisponibleMl());
        assertEquals(5, c.granosDisponiblesG());
    }

    @Test
    @DisplayName("Impide sobrecargar agua o granos")
    void sobrecarga() {
        Cafetera c = new Cafetera(100, 50);
        assertThrows(IllegalStateException.class, () -> c.cargarAgua(101));
        assertThrows(IllegalStateException.class, () -> c.cargarGranos(51));
    }

    @Test
    @DisplayName("Vaciar deja recursos en cero")
    void vaciar() {
        Cafetera c = new Cafetera(200, 50);
        c.cargarAgua(100);
        c.cargarGranos(20);
        c.vaciar();
        assertEquals(0, c.aguaDisponibleMl());
        assertEquals(0, c.granosDisponiblesG());
    }
}
