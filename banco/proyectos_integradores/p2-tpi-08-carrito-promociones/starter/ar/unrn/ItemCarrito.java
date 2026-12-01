package ar.unrn;

public record ItemCarrito(String codigo, String categoria, double precioUnitario, int cantidad) {
    public ItemCarrito {
        if (codigo == null || codigo.isBlank() || categoria == null || categoria.isBlank()
                || precioUnitario <= 0 || cantidad <= 0) {
            throw new IllegalArgumentException("Item inválido");
        }
    }

    public double subtotal() {
        return precioUnitario * cantidad;
    }
}
