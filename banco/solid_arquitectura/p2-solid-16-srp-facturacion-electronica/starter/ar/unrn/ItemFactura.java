package ar.unrn;

public record ItemFactura(String descripcion, int cantidad, double precioUnitario, double alicuotaIva) {
    public ItemFactura {
        // TODO: validar parámetros
    }
}
