package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentaBancariaTest {

    @Test
    @DisplayName("Permite extraer hasta el límite exacto de descubierto")
    void extraeHastaDescubierto() {
        CuentaBancaria c = new CuentaBancaria("001", 1000, 500);
        c.extraer(1500);
        assertEquals(-500, c.saldoCentavos());
    }

    @Test
    @DisplayName("Transferencia exitosa mueve saldo entre cuentas")
    void transferenciaExitosa() {
        CuentaBancaria origen = new CuentaBancaria("001", 2000, 0);
        CuentaBancaria destino = new CuentaBancaria("002", 500, 0);
        origen.transferirA(destino, 1200);
        assertEquals(800, origen.saldoCentavos());
        assertEquals(1700, destino.saldoCentavos());
    }

    @Test
    @DisplayName("Transferencia fallida no modifica ninguna de las dos cuentas")
    void transferenciaFallidaEsAtomica() {
        CuentaBancaria origen = new CuentaBancaria("001", 500, 0);
        CuentaBancaria destino = new CuentaBancaria("002", 1000, 0);
        assertThrows(SaldoInsuficienteException.class, () -> origen.transferirA(destino, 600));
        assertEquals(500, origen.saldoCentavos());
        assertEquals(1000, destino.saldoCentavos());
    }

    @Test
    @DisplayName("Rechaza transferencia a sí misma y saldo inicial por debajo del descubierto")
    void rechazaContratos() {
        CuentaBancaria c = new CuentaBancaria("001", 1000, 100);
        assertThrows(IllegalArgumentException.class, () -> c.transferirA(c, 100));
        assertThrows(IllegalArgumentException.class, () -> new CuentaBancaria("002", -200, 100));
    }
}
