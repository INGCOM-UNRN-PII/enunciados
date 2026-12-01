package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductoFacturableTest {

    @Test
    @DisplayName("Calcula precio final con descuento válido")
    void precioFinalValido() {
        ProductoFacturable p = new ProductoFacturable("P-01", 1000.0, 20, 5);
        assertEquals(800.0, p.precioFinal(), 1e-6);
        p.descontarStock(3);
        assertEquals(2, p.stock());
    }

    @Test
    @DisplayName("Constructor rechaza invariantes inválidas")
    void constructorInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new ProductoFacturable(" ", 100, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> new ProductoFacturable("A1", 0, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> new ProductoFacturable("A1", 100, 101, 1));
        assertThrows(IllegalArgumentException.class, () -> new ProductoFacturable("A1", 100, 0, -1));
    }

    @Test
    @DisplayName("Mutación fallida conserva el estado previo intacto")
    void atomicidadAnteError() {
        ProductoFacturable p = new ProductoFacturable("P-02", 500.0, 10, 4);

        assertThrows(IllegalArgumentException.class, () -> p.cambiarPrecio(-50));
        assertEquals(500.0, p.precioBase());

        assertThrows(IllegalArgumentException.class, () -> p.aplicarDescuento(150));
        assertEquals(10, p.descuentoPorcentaje());

        assertThrows(IllegalStateException.class, () -> p.descontarStock(10));
        assertEquals(4, p.stock());
    }

    @Test
    @DisplayName("descontarStock rechaza cantidad no positiva")
    void descontarCantidadInvalida() {
        ProductoFacturable p = new ProductoFacturable("P-03", 100.0, 0, 5);
        assertThrows(IllegalArgumentException.class, () -> p.descontarStock(0));
        assertThrows(IllegalArgumentException.class, () -> p.descontarStock(-2));
    }
}
