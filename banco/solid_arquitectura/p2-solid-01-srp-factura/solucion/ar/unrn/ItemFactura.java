package ar.unrn;

public class ItemFactura {
    private final String descripcion;
    private final int cantidad;
    private final double precioUnitario;

    public ItemFactura(String descripcion, int cantidad, double precioUnitario) {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción es obligatoria");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        if (precioUnitario < 0) {
            throw new IllegalArgumentException("El precio unitario no puede ser negativo");
        }
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String descripcion() { return descripcion; }
    public int cantidad() { return cantidad; }
    public double precioUnitario() { return precioUnitario; }
    public double subtotal() { return cantidad * precioUnitario; }
}
