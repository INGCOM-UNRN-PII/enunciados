package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class CheckoutDipTest {
    @Test
    @DisplayName("Aprueba cobro dentro del límite y lo registra")
    void cobroAprobado() {
        List<String> log = new ArrayList<>();
        ServicioCheckout chk = new ServicioCheckout(new PasarelaSimulada(1000), (id, r) -> log.add(id + ":" + r.aprobado()));
        ResultadoCobro res = chk.procesarPago("O-1", "4111", 500);
        assertTrue(res.aprobado());
        assertEquals("TX-1", res.codigoTransaccion());
        assertEquals(List.of("O-1:true"), log);
    }

    @Test
    @DisplayName("Rechaza cobro que supera el límite y también lo registra")
    void cobroRechazado() {
        List<String> log = new ArrayList<>();
        ServicioCheckout chk = new ServicioCheckout(new PasarelaSimulada(100), (id, r) -> log.add(id + ":" + r.aprobado()));
        ResultadoCobro res = chk.procesarPago("O-2", "4111", 250);
        assertFalse(res.aprobado());
        assertEquals("Fondos insuficientes", res.mensajeError());
        assertEquals(List.of("O-2:false"), log);
    }

    @Test
    @DisplayName("Secuencia de transacciones se incrementa por cada cobro aprobado")
    void secuenciaTransacciones() {
        PasarelaSimulada p = new PasarelaSimulada(500);
        ServicioCheckout chk = new ServicioCheckout(p, (id, r) -> {});
        assertEquals("TX-1", chk.procesarPago("1", "4111", 10).codigoTransaccion());
        assertEquals("TX-2", chk.procesarPago("2", "4111", 20).codigoTransaccion());
    }

    @Test
    @DisplayName("Valida parámetros de entrada en procesarPago")
    void validaEntradas() {
        ServicioCheckout chk = new ServicioCheckout(new PasarelaSimulada(500), (id, r) -> {});
        assertThrows(IllegalArgumentException.class, () -> chk.procesarPago("", "4111", 10));
        assertThrows(IllegalArgumentException.class, () -> chk.procesarPago("1", "4111", 0));
    }
}
