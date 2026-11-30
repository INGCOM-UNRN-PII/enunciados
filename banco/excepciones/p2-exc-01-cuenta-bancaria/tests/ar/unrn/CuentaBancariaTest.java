package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CuentaBancariaTest {
    @Test
    @DisplayName("Deposita, extrae y transfiere correctamente")
    void flujoNormal() throws SaldoInsuficienteException {
        CuentaBancaria origen = new CuentaBancaria(1000);
        CuentaBancaria destino = new CuentaBancaria(200);
        origen.depositar(500);
        origen.transferirA(destino, 800);
        assertEquals(700, origen.saldo(), 1e-6);
        assertEquals(1000, destino.saldo(), 1e-6);
    }

    @Test
    @DisplayName("Lanza SaldoInsuficienteException sin modificar saldos")
    void saldoInsuficiente() {
        CuentaBancaria c1 = new CuentaBancaria(100);
        CuentaBancaria c2 = new CuentaBancaria(50);
        assertThrows(SaldoInsuficienteException.class, () -> c1.transferirA(c2, 200));
        assertEquals(100, c1.saldo(), 1e-6);
        assertEquals(50, c2.saldo(), 1e-6);
    }

    @Test
    @DisplayName("Lanza MontoInvalidoException ante montos no positivos")
    void montosInvalidos() {
        assertThrows(MontoInvalidoException.class, () -> new CuentaBancaria(-1));
        CuentaBancaria c = new CuentaBancaria(100);
        assertThrows(MontoInvalidoException.class, () -> c.depositar(0));
        assertThrows(MontoInvalidoException.class, () -> c.extraer(-10));
    }

    @Test
    @DisplayName("Rechaza destino nulo en transferencia")
    void destinoNulo() {
        CuentaBancaria c = new CuentaBancaria(100);
        assertThrows(IllegalArgumentException.class, () -> c.transferirA(null, 50));
    }
}
