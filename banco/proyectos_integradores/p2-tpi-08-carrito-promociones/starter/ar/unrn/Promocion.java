package ar.unrn;

import java.util.List;

public interface Promocion {
    double calcularDescuento(List<ItemCarrito> items);
}
