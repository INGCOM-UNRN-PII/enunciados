package ar.unrn;

import java.util.Objects;

public final class ItemPedido {
    private final String sku;
    private final int cantidad;
    private final long precioUnitarioCentavos;

    public ItemPedido(String sku, int cantidad, long precioUnitarioCentavos) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("El SKU es obligatorio");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        if (precioUnitarioCentavos < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.sku = sku.trim();
        this.cantidad = cantidad;
        this.precioUnitarioCentavos = precioUnitarioCentavos;
    }

    public String sku() {
        return sku;
    }

    public int cantidad() {
        return cantidad;
    }

    public long precioUnitarioCentavos() {
        return precioUnitarioCentavos;
    }

    public long subtotalCentavos() {
        return cantidad * precioUnitarioCentavos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ItemPedido that)) return false;
        return cantidad == that.cantidad
                && precioUnitarioCentavos == that.precioUnitarioCentavos
                && sku.equals(that.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku, cantidad, precioUnitarioCentavos);
    }
}
