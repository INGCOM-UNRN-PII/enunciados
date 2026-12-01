package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EstacionamientoTest {
    @Test
    @DisplayName("Ingreso y egreso calculan tarifa correctamente")
    void ingresoYEgreso() {
        Estacionamiento est = new Estacionamiento(2, 1500.0);
        est.ingresar("AA123BB", 10);
        assertEquals(1, est.lugaresDisponibles());
        assertTrue(est.estaEstacionado("aa123bb"));
        double cobro = est.egresar("AA123BB", 13);
        assertEquals(4500.0, cobro, 0.001);
        assertEquals(2, est.lugaresDisponibles());
    }

    @Test
    @DisplayName("Egreso en la misma hora cobra mínimo 1 hora")
    void minimoUnaHora() {
        Estacionamiento est = new Estacionamiento(5, 1000.0);
        est.ingresar("AB999CD", 8);
        assertEquals(1000.0, est.egresar("AB999CD", 8), 0.001);
    }

    @Test
    @DisplayName("Impide superar capacidad o duplicar patente")
    void capacidadYDuplicados() {
        Estacionamiento est = new Estacionamiento(1, 1000.0);
        est.ingresar("AAA111", 9);
        assertThrows(IllegalStateException.class, () -> est.ingresar("AAA111", 10));
        assertThrows(IllegalStateException.class, () -> est.ingresar("BBB222", 10));
    }

    @Test
    @DisplayName("Rechaza hora de salida anterior o vehículo ausente")
    void erroresEgreso() {
        Estacionamiento est = new Estacionamiento(2, 1000.0);
        assertThrows(IllegalStateException.class, () -> est.egresar("ZZZ999", 12));
        est.ingresar("ZZZ999", 14);
        assertThrows(IllegalArgumentException.class, () -> est.egresar("ZZZ999", 12));
    }
}
