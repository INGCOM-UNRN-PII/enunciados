package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CajaRegistradoraTest {
    @Test
    @DisplayName("Ciclo completo de apertura, ventas, devolución y cierre")
    void cicloCompleto() {
        CajaRegistradora caja = new CajaRegistradora();
        assertFalse(caja.estaAbierta());
        caja.abrir(5000.0);
        caja.registrarVenta(2500.0);
        caja.registrarVenta(1500.0);
        caja.registrarDevolucion(1000.0);
        assertEquals(3, caja.cantidadOperaciones());
        assertEquals(8000.0, caja.saldoActual(), 0.001);
        assertEquals(8000.0, caja.cerrar(), 0.001);
        assertFalse(caja.estaAbierta());
        assertEquals(0.0, caja.saldoActual(), 0.001);
    }

    @Test
    @DisplayName("Impide operar con la caja cerrada")
    void operarCerrada() {
        CajaRegistradora caja = new CajaRegistradora();
        assertThrows(IllegalStateException.class, () -> caja.registrarVenta(100));
        assertThrows(IllegalStateException.class, () -> caja.registrarDevolucion(50));
        assertThrows(IllegalStateException.class, caja::cerrar);
    }

    @Test
    @DisplayName("Impide devolución mayor al saldo")
    void devolucionExcesiva() {
        CajaRegistradora caja = new CajaRegistradora();
        caja.abrir(1000.0);
        assertThrows(IllegalStateException.class, () -> caja.registrarDevolucion(1500.0));
    }

    @Test
    @DisplayName("Impide doble apertura o montos inválidos")
    void validaciones() {
        CajaRegistradora caja = new CajaRegistradora();
        assertThrows(IllegalArgumentException.class, () -> caja.abrir(-10));
        caja.abrir(100);
        assertThrows(IllegalStateException.class, () -> caja.abrir(200));
        assertThrows(IllegalArgumentException.class, () -> caja.registrarVenta(0));
    }
}
