package ar.unrn;

public record ItemFactura(String descripcion, int cantidad, double precioUnitario, double alicuotaIva) {
    public ItemFactura {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("Descripción inválida");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad debe ser mayor a cero");
        }
        if (precioUnitario < 0) {
            throw new IllegalArgumentException("Precio negativo");
        }
        if (alicuotaIva < 0 || alicuotaIva > 1.0) {
            throw new IllegalArgumentException("Alícuota fuera de rango");
        }
    }
}
