package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PedidoInmutableTest {
    @Test
    @DisplayName("Agregar ítem y confirmar no mutan el pedido original")
    void inmutabilidadYTotal() {
        PedidoInmutable p1 = new PedidoInmutable("P-01", List.of(new ItemPedido("A1", 2, 500)));
        PedidoInmutable p2 = p1.agregarItem(new ItemPedido("B2", 1, 300));
        PedidoInmutable p3 = p2.confirmar();

        assertEquals(1, p1.items().size());
        assertEquals(1000, p1.totalCentavos());
        assertEquals(EstadoPedido.PENDIENTE, p1.estado());

        assertEquals(1300, p2.totalCentavos());
        assertEquals(EstadoPedido.CONFIRMADO, p3.estado());
    }

    @Test
    @DisplayName("No permite modificar ni cancelar un pedido confirmado")
    void transicionesInvalidas() {
        PedidoInmutable p = new PedidoInmutable("P-02", List.of(new ItemPedido("A1", 1, 100))).confirmar();
        assertThrows(IllegalStateException.class, () -> p.agregarItem(new ItemPedido("B2", 1, 50)));
        assertThrows(IllegalStateException.class, p::cancelar);
        assertThrows(IllegalStateException.class, p::confirmar);
    }

    @Test
    @DisplayName("Cancelar desde pendiente funciona correctamente")
    void cancelarPendiente() {
        PedidoInmutable p = new PedidoInmutable("P-03", List.of(new ItemPedido("A1", 1, 100))).cancelar();
        assertEquals(EstadoPedido.CANCELADO, p.estado());
    }

    @Test
    @DisplayName("Rechaza ítems vacíos o argumentos inválidos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new PedidoInmutable("P-04", List.of()));
        assertThrows(IllegalArgumentException.class, () -> new ItemPedido(" ", 1, 100));
        assertThrows(IllegalArgumentException.class, () -> new ItemPedido("A", 0, 100));
    }
}
