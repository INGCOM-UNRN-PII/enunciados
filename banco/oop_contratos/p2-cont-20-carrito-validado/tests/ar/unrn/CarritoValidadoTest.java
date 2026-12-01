package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarritoValidadoTest {
    @Test
    @DisplayName("Agrega productos, acumula cantidades y calcula total")
    void agregarYTotal() {
        CarritoValidado carrito = new CarritoValidado(10_000, 3);
        ProductoCatalogo p1 = new ProductoCatalogo("P1", "Yerba", 1500);
        carrito.agregar(p1, 2);
        carrito.agregar(p1, 1);
        assertEquals(3, carrito.cantidadDe("P1"));
        assertEquals(4500, carrito.totalCentavos());
    }

    @Test
    @DisplayName("Respeta tope máximo y límite de productos distintos")
    void limites() {
        CarritoValidado carrito = new CarritoValidado(5000, 2);
        carrito.agregar(new ProductoCatalogo("P1", "A", 2000), 1);
        carrito.agregar(new ProductoCatalogo("P2", "B", 2000), 1);
        assertThrows(IllegalStateException.class,
                () -> carrito.agregar(new ProductoCatalogo("P3", "C", 500), 1));
        assertThrows(IllegalStateException.class,
                () -> carrito.agregar(new ProductoCatalogo("P1", "A", 2000), 1));
        assertEquals(4000, carrito.totalCentavos());
    }

    @Test
    @DisplayName("Quitar producto libera cupo y actualiza total")
    void quitarProducto() {
        CarritoValidado carrito = new CarritoValidado(5000, 1);
        carrito.agregar(new ProductoCatalogo("P1", "A", 2000), 1);
        carrito.quitar("P1");
        assertEquals(0, carrito.cantidadDe("P1"));
        carrito.agregar(new ProductoCatalogo("P2", "B", 3000), 1);
        assertEquals(3000, carrito.totalCentavos());
    }

    @Test
    @DisplayName("Mapa retornado es copia inmutable")
    void copiaInmutable() {
        CarritoValidado carrito = new CarritoValidado(5000, 2);
        carrito.agregar(new ProductoCatalogo("P1", "A", 1000), 1);
        assertThrows(UnsupportedOperationException.class, () -> carrito.cantidadesPorCodigo().put("X", 1));
    }
}
