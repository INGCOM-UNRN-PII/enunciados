package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProcesadorPagosTest {

    @Test
    @DisplayName("Pago exitoso descuenta saldo")
    void pagoExitoso() throws FondosInsuficientesException {
        ProcesadorPagos p = new ProcesadorPagos(1000.0, false);
        p.pagar(250.0);
        assertEquals(750.0, p.saldo(), 1e-6);
    }

    @Test
    @DisplayName("Fondos insuficientes lanza excepción checked y es recuperable en intentarPagoSeguro")
    void fondosInsuficientesRecuperable() {
        ProcesadorPagos p = new ProcesadorPagos(100.0, false);
        assertThrows(FondosInsuficientesException.class, () -> p.pagar(200.0));
        assertFalse(p.intentarPagoSeguro(200.0));
        assertEquals(100.0, p.saldo(), 1e-6);
    }

    @Test
    @DisplayName("Cuenta bloqueada lanza excepción unchecked que no es tragada por intentarPagoSeguro")
    void cuentaBloqueadaNoSeTraga() {
        ProcesadorPagos p = new ProcesadorPagos(500.0, true);
        assertThrows(CuentaBloqueadaException.class, () -> p.pagar(50.0));
        assertThrows(CuentaBloqueadaException.class, () -> p.intentarPagoSeguro(50.0));
    }

    @Test
    @DisplayName("Precondiciones inválidas lanzan IllegalArgumentException")
    void precondiciones() {
        assertThrows(IllegalArgumentException.class, () -> new ProcesadorPagos(-1, false));
        ProcesadorPagos p = new ProcesadorPagos(100.0, false);
        assertThrows(IllegalArgumentException.class, () -> p.intentarPagoSeguro(0));
    }
}
