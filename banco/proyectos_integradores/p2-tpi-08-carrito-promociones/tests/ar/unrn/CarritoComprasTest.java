package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarritoComprasTest {

    @Test
    @DisplayName("Combina descuento por categoría y 2x1 correctamente")
    void promocionesCombinadas() {
        CarritoCompras carrito = new CarritoCompras();
        carrito.agregarItem(new ItemCarrito("GALLE", "Alimentos", 100.0, 3));
        carrito.agregarItem(new ItemCarrito("MOUSE", "Tech", 2000.0, 1));
        carrito.agregarPromocion(new PromocionDosPorUno("GALLE"));
        carrito.agregarPromocion(new DescuentoPorcentajeCategoria("Tech", 10.0));

        assertEquals(2300.0, carrito.subtotalBruto());
        assertEquals(2000.0, carrito.totalAPagar());
    }

    @Test
    @DisplayName("Total a pagar nunca es negativo aunque descuentos superen subtotal")
    void topeCero() {
        CarritoCompras carrito = new CarritoCompras();
        carrito.agregarItem(new ItemCarrito("P1", "Cat", 100.0, 2));
        carrito.agregarPromocion(new PromocionDosPorUno("P1"));
        carrito.agregarPromocion(new DescuentoPorcentajeCategoria("Cat", 80.0));
        assertEquals(0.0, carrito.totalAPagar());
    }

    @Test
    @DisplayName("Carrito vacío tiene subtotal y total 0")
    void carritoVacio() {
        CarritoCompras carrito = new CarritoCompras();
        assertEquals(0.0, carrito.subtotalBruto());
        assertEquals(0.0, carrito.totalAPagar());
    }

    @Test
    @DisplayName("Valida parámetros de items y promociones")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new ItemCarrito("A", "B", 0, 1));
        assertThrows(IllegalArgumentException.class, () -> new DescuentoPorcentajeCategoria("Cat", 110));
        assertThrows(IllegalArgumentException.class, () -> new PromocionDosPorUno(""));
    }
}
