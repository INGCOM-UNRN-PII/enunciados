package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TanqueCombustibleTest {
    @Test
    @DisplayName("Cargar retorna excedente cuando supera la capacidad")
    void cargarConExcedente() {
        TanqueCombustible t = new TanqueCombustible(50.0, 8.0);
        assertEquals(0.0, t.cargar(30.0), 0.001);
        assertEquals(10.0, t.cargar(30.0), 0.001);
        assertEquals(50.0, t.nivelActual(), 0.001);
        assertEquals(100.0, t.porcentajeLlenado(), 0.001);
    }

    @Test
    @DisplayName("Recorrer descuenta combustible y actualiza autonomía")
    void recorrerYAutonomia() {
        TanqueCombustible t = new TanqueCombustible(50.0, 10.0);
        t.cargar(25.0);
        assertEquals(250.0, t.autonomiaRestanteKm(), 0.001);
        t.recorrer(100.0);
        assertEquals(15.0, t.nivelActual(), 0.001);
        assertEquals(150.0, t.autonomiaRestanteKm(), 0.001);
    }

    @Test
    @DisplayName("Impide recorrer más allá de la autonomía sin consumir")
    void recorridoInsuficiente() {
        TanqueCombustible t = new TanqueCombustible(40.0, 8.0);
        t.cargar(8.0);
        assertThrows(IllegalStateException.class, () -> t.recorrer(150.0));
        assertEquals(8.0, t.nivelActual(), 0.001);
    }

    @Test
    @DisplayName("Rechaza parámetros inválidos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new TanqueCombustible(0, 8));
        TanqueCombustible t = new TanqueCombustible(40, 8);
        assertThrows(IllegalArgumentException.class, () -> t.cargar(-5));
        assertThrows(IllegalArgumentException.class, () -> t.recorrer(0));
    }
}
