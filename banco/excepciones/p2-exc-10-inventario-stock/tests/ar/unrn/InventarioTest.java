package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventarioTest {
    @Test
    @DisplayName("Agrega y descuenta stock correctamente")
    void agregarYDescontar() throws StockInsuficienteException {
        Inventario inv = new Inventario();
        inv.agregar("SKU-1", 10);
        inv.agregar("SKU-1", 5);
        inv.descontar("SKU-1", 6);
        assertEquals(9, inv.stockDe("SKU-1"));
    }

    @Test
    @DisplayName("Lanza StockInsuficienteException con disponible y solicitado")
    void stockInsuficiente() {
        Inventario inv = new Inventario();
        inv.agregar("SKU-1", 3);
        StockInsuficienteException ex = assertThrows(StockInsuficienteException.class,
            () -> inv.descontar("SKU-1", 5));
        assertEquals(3, ex.disponible());
        assertEquals(5, ex.solicitado());
    }

    @Test
    @DisplayName("Lanza ProductoNoEncontradoException para SKU desconocido")
    void skuDesconocido() {
        Inventario inv = new Inventario();
        assertThrows(ProductoNoEncontradoException.class, () -> inv.stockDe("NO-EXISTE"));
        assertThrows(ProductoNoEncontradoException.class, () -> inv.descontar("NO-EXISTE", 1));
    }

    @Test
    @DisplayName("Rechaza cantidades no positivas o SKU vacío")
    void argumentosInvalidos() {
        Inventario inv = new Inventario();
        assertThrows(IllegalArgumentException.class, () -> inv.agregar("", 5));
        assertThrows(IllegalArgumentException.class, () -> inv.agregar("A", 0));
    }
}
