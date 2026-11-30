package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentasTest {

    @Test
    @DisplayName("CajaAhorro cobra comisión luego de agotar extracciones gratis y reinicia en cierre")
    void cajaAhorroComisionYCierre() {
        CajaAhorro ca = new CajaAhorro(1000.0, 1);
        ca.extraer(200.0); // gratis -> 800
        ca.extraer(200.0); // +100 comision -> 500
        assertEquals(500.0, ca.saldo(), 0.01);

        ca.aplicarCierreMensual(); // 505 y reinicia contador
        ca.extraer(5.0); // gratis -> 500
        assertEquals(500.0, ca.saldo(), 0.01);
    }

    @Test
    @DisplayName("CuentaCorriente usa descubierto y cobra 5% de interés en cierre")
    void cuentaCorrienteDescubierto() {
        CuentaCorriente cc = new CuentaCorriente(100.0, 500.0);
        cc.extraer(300.0); // saldo -200
        assertEquals(-200.0, cc.saldo(), 0.01);
        cc.aplicarCierreMensual(); // -200 - 10 = -210
        assertEquals(-210.0, cc.saldo(), 0.01);
    }

    @Test
    @DisplayName("CuentaCorriente no cobra interés si tiene saldo positivo")
    void cuentaCorrienteSaldoPositivo() {
        CuentaCorriente cc = new CuentaCorriente(1000.0, 500.0);
        cc.aplicarCierreMensual();
        assertEquals(1000.0, cc.saldo(), 0.01);
    }

    @Test
    @DisplayName("Rechaza extracciones que superen el límite")
    void rechazaSaldoInsuficiente() {
        Cuenta ca = new CajaAhorro(100.0, 0);
        assertThrows(IllegalStateException.class, () -> ca.extraer(50.0)); // 50 + 100 > 100
        Cuenta cc = new CuentaCorriente(100.0, 100.0);
        assertThrows(IllegalStateException.class, () -> cc.extraer(201.0));
    }
}
