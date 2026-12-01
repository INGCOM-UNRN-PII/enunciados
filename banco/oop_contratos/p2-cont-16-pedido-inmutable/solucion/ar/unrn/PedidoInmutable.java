package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public final class PedidoInmutable {
    private final String id;
    private final List<ItemPedido> items;
    private final EstadoPedido estado;

    public PedidoInmutable(String id, List<ItemPedido> items) {
        this(id, items, EstadoPedido.PENDIENTE);
    }

    private PedidoInmutable(String id, List<ItemPedido> items, EstadoPedido estado) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id es obligatorio");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("El pedido debe tener al menos un ítem");
        }
        for (ItemPedido item : items) {
            if (item == null) {
                throw new IllegalArgumentException("Ningún ítem puede ser nulo");
            }
        }
        this.id = id.trim();
        this.items = List.copyOf(items);
        this.estado = estado;
    }

    public PedidoInmutable agregarItem(ItemPedido nuevo) {
        if (estado != EstadoPedido.PENDIENTE) {
            throw new IllegalStateException("Solo se pueden agregar ítems a pedidos pendientes");
        }
        if (nuevo == null) {
            throw new IllegalArgumentException("El ítem no puede ser nulo");
        }
        List<ItemPedido> nuevos = new ArrayList<>(items);
        nuevos.add(nuevo);
        return new PedidoInmutable(id, nuevos, estado);
    }

    public PedidoInmutable confirmar() {
        if (estado != EstadoPedido.PENDIENTE) {
            throw new IllegalStateException("Solo se puede confirmar un pedido pendiente");
        }
        return new PedidoInmutable(id, items, EstadoPedido.CONFIRMADO);
    }

    public PedidoInmutable cancelar() {
        if (estado != EstadoPedido.PENDIENTE) {
            throw new IllegalStateException("Solo se puede cancelar un pedido pendiente");
        }
        return new PedidoInmutable(id, items, EstadoPedido.CANCELADO);
    }

    public long totalCentavos() {
        long total = 0;
        for (ItemPedido item : items) {
            total += item.subtotalCentavos();
        }
        return total;
    }

    public EstadoPedido estado() {
        return estado;
    }

    public List<ItemPedido> items() {
        return items;
    }

    public String id() {
        return id;
    }
}
