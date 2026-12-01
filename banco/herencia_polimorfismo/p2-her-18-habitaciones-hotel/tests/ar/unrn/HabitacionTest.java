package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HabitacionTest {
    @Test
    @DisplayName("Calcula tarifa estándar y suite")
    void estandarYSuite() {
        Habitacion est = new HabitacionEstandar(101, 10000);
        Habitacion suite = new Suite(201, 20000, 3000);
        assertEquals(30000, est.calcularTarifaCentavos(3, 2));
        assertEquals(46000, suite.calcularTarifaCentavos(2, 4));
    }

    @Test
    @DisplayName("Cabaña familiar aplica 15% de descuento desde 5 noches")
    void cabaniaDescuento() {
        Habitacion cab = new CabaniaFamiliar(1, 10000, 6);
        assertEquals(40000, cab.calcularTarifaCentavos(4, 5));
        assertEquals(42500, cab.calcularTarifaCentavos(5, 5));
    }

    @Test
    @DisplayName("Rechaza exceso de huéspedes")
    void excesoHuespedes() {
        Habitacion est = new HabitacionEstandar(102, 10000);
        assertThrows(IllegalStateException.class, () -> est.calcularTarifaCentavos(2, 3));
    }

    @Test
    @DisplayName("Valida argumentos inválidos")
    void validaciones() {
        Habitacion suite = new Suite(202, 15000, 1000);
        assertThrows(IllegalArgumentException.class, () -> suite.calcularTarifaCentavos(0, 1));
        assertThrows(IllegalArgumentException.class, () -> new Suite(1, 100, -1));
    }
}
