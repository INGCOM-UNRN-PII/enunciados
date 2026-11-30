package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MediosPagoTest {

    private final CajaCobro caja = new CajaCobro();

    @Test
    @DisplayName("Efectivo aplica 10% de descuento")
    void efectivo() {
        assertEquals(900.0, caja.cobrar(1000.0, new PagoEfectivo()), 0.01);
    }

    @Test
    @DisplayName("Tarjeta en 1 cuota sin recargo y en 3 cuotas con 15% de recargo")
    void tarjeta() {
        assertEquals(1000.0, caja.cobrar(1000.0, new PagoTarjetaCredito(1)), 0.01);
        assertEquals(1150.0, caja.cobrar(1000.0, new PagoTarjetaCredito(3)), 0.01);
    }

    @Test
    @DisplayName("Transferencia rechaza montos mayores al tope")
    void transferenciaTope() {
        MedioPago tr = new PagoTransferencia(5000.0);
        assertEquals(5000.0, caja.cobrar(5000.0, tr), 0.01);
        assertThrows(IllegalStateException.class, () -> caja.cobrar(5001.0, tr));
    }

    @Test
    @DisplayName("Tarjeta rechaza más de 6 cuotas")
    void tarjetaCuotasInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> new PagoTarjetaCredito(7));
    }
}
