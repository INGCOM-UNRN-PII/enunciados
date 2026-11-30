package ar.unrn;
public record Producto(String codigo, String nombre, double precio) implements Comparable<Producto> {
    public Producto {
        if (codigo == null || codigo.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Código y nombre obligatorios");
        }
        if (precio <= 0) throw new IllegalArgumentException("Precio positivo");
    }
    @Override
    public int compareTo(Producto otro) {
        return this.codigo.compareTo(otro.codigo);
    }
}
