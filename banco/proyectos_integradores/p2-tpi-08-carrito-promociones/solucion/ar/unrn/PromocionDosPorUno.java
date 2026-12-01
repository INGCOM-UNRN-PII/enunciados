package ar.unrn;

import java.util.List;

public class PromocionDosPorUno implements Promocion {
    private final String codigoProducto;

    public PromocionDosPorUno(String codigoProducto) {
        if (codigoProducto == null || codigoProducto.isBlank()) {
            throw new IllegalArgumentException("Código inválido");
        }
        this.codigoProducto = codigoProducto;
    }

    @Override
    public double calcularDescuento(List<ItemCarrito> items) {
        double descuento = 0;
        for (ItemCarrito item : items) {
            if (item.codigo().equals(codigoProducto)) {
                descuento += (item.cantidad() / 2) * item.precioUnitario();
            }
        }
        return descuento;
    }
}
