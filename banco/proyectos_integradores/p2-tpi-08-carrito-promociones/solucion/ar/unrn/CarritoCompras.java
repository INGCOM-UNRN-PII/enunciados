package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class CarritoCompras {
    private final List<ItemCarrito> items = new ArrayList<>();
    private final List<Promocion> promociones = new ArrayList<>();

    public void agregarItem(ItemCarrito item) {
        if (item == null) {
            throw new IllegalArgumentException("Item nulo");
        }
        items.add(item);
    }

    public void agregarPromocion(Promocion promo) {
        if (promo == null) {
            throw new IllegalArgumentException("Promoción nula");
        }
        promociones.add(promo);
    }

    public double subtotalBruto() {
        double total = 0;
        for (ItemCarrito item : items) {
            total += item.subtotal();
        }
        return total;
    }

    public double totalAPagar() {
        List<ItemCarrito> copia = List.copyOf(items);
        double descuento = 0;
        for (Promocion p : promociones) {
            descuento += p.calcularDescuento(copia);
        }
        return Math.max(0.0, subtotalBruto() - descuento);
    }
}
