package ar.unrn;

public record Producto(String codigo, String nombre, double precio, int stock) {
    public Producto {
        if (codigo == null || codigo.isBlank() || nombre == null || nombre.isBlank() || precio < 0 || stock < 0) {
            throw new IllegalArgumentException("Datos de producto inválidos");
        }
    }
}
