package ar.unrn;

import java.util.List;

public final class OrdenCompra {
    private final List<ItemOrden> items;

    public OrdenCompra(List<ItemOrden> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("La orden debe tener al menos un ítem");
        }
        this.items = List.copyOf(items);
    }

    public List<ItemOrden> items() {
        return items;
    }

    public long totalCentavos() {
        long total = 0;
        for (ItemOrden item : items) {
            total += item.subtotalCentavos();
        }
        return total;
    }
}
