package ar.unrn;

public record ItemOrden(String producto, int cantidad, long precioUnitarioCentavos) {
    public ItemOrden {
        if (producto == null || producto.isBlank()) throw new IllegalArgumentException("Producto obligatorio");
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad positiva");
        if (precioUnitarioCentavos <= 0) throw new IllegalArgumentException("Precio positivo");
    }

    public long subtotalCentavos() {
        return (long) cantidad * precioUnitarioCentavos;
    }
}
