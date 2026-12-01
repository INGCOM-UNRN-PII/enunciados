package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CuentaCorrienteTest {
    @Test
    @DisplayName("Permite extraer usando el límite de descubierto")
    void extraccionConDescubierto() {
        CuentaCorriente cuenta = new CuentaCorriente("Ana", 1000.0, 500.0);
        cuenta.extraer(1300.0);
        assertEquals(-300.0, cuenta.saldo(), 0.001);
        assertTrue(cuenta.estaEnDescubierto());
        assertEquals(200.0, cuenta.disponibleTotal(), 0.001);
    }

    @Test
    @DisplayName("Depositar cubre el descubierto")
    void depositarCubreDescubierto() {
        CuentaCorriente cuenta = new CuentaCorriente("Luis", 100.0, 400.0);
        cuenta.extraer(300.0);
        cuenta.depositar(250.0);
        assertEquals(50.0, cuenta.saldo(), 0.001);
        assertFalse(cuenta.estaEnDescubierto());
    }

    @Test
    @DisplayName("Rechaza extracción que supera el disponible total")
    void rechazaExtraccionExcesiva() {
        CuentaCorriente cuenta = new CuentaCorriente("Sofía", 500.0, 200.0);
        assertThrows(IllegalStateException.class, () -> cuenta.extraer(701.0));
    }

    @Test
    @DisplayName("Valida parámetros de construcción y montos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new CuentaCorriente(" ", 100, 100));
        assertThrows(IllegalArgumentException.class, () -> new CuentaCorriente("Ana", -1, 100));
        CuentaCorriente cuenta = new CuentaCorriente("Ana", 100, 100);
        assertThrows(IllegalArgumentException.class, () -> cuenta.depositar(0));
        assertThrows(IllegalArgumentException.class, () -> cuenta.extraer(-10));
    }
}
