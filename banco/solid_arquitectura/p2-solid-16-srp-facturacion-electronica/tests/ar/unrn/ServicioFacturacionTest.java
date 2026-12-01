package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ServicioFacturacionTest {
    @Test
    @DisplayName("Calcula totales y emite factura con CAE incremental")
    void emiteFacturaCorrectamente() {
        var servicio = new ServicioFacturacion(new CalculadoraFactura(), new AutorizadorFiscalSimulado("CAE"), new FormateadorFactura());
        var items = List.of(
                new ItemFactura("Teclado", 2, 100.0, 0.21),
                new ItemFactura("Mouse", 1, 50.0, 0.105)
        );
        FacturaEmitida emitida = servicio.emitir("20-12345678-9", items);
        assertEquals(250.0, emitida.totales().subtotalNeto(), 0.001);
        assertEquals(47.25, emitida.totales().totalIva(), 0.001);
        assertEquals(297.25, emitida.totales().totalFinal(), 0.001);
        assertEquals("CAE-1", emitida.cae());
        assertEquals("CUIT:20-12345678-9|TOTAL:297.25|CAE:CAE-1", emitida.comprobante());
    }

    @Test
    @DisplayName("Rechaza lista de ítems vacía")
    void rechazaListaVacia() {
        var servicio = new ServicioFacturacion(new CalculadoraFactura(), new AutorizadorFiscalSimulado("CAE"), new FormateadorFactura());
        assertThrows(IllegalArgumentException.class, () -> servicio.emitir("20-12345678-9", List.of()));
    }

    @Test
    @DisplayName("Valida parámetros inválidos en ItemFactura")
    void validaItemInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new ItemFactura("", 1, 10.0, 0.21));
        assertThrows(IllegalArgumentException.class, () -> new ItemFactura("A", 0, 10.0, 0.21));
        assertThrows(IllegalArgumentException.class, () -> new ItemFactura("A", 1, -1.0, 0.21));
        assertThrows(IllegalArgumentException.class, () -> new ItemFactura("A", 1, 10.0, 1.5));
    }

    @Test
    @DisplayName("Rechaza CUIT en blanco")
    void rechazaCuitBlanco() {
        var servicio = new ServicioFacturacion(new CalculadoraFactura(), new AutorizadorFiscalSimulado("CAE"), new FormateadorFactura());
        var items = List.of(new ItemFactura("Cable", 1, 10.0, 0.21));
        assertThrows(IllegalArgumentException.class, () -> servicio.emitir("   ", items));
    }
}
