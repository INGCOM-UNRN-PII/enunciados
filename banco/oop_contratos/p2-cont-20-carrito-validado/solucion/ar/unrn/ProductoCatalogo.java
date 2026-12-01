package ar.unrn;

import java.util.Objects;

public final class ProductoCatalogo {
    private final String codigo;
    private final String nombre;
    private final long precioCentavos;

    public ProductoCatalogo(String codigo, String nombre, long precioCentavos) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (precioCentavos <= 0) {
            throw new IllegalArgumentException("El precio debe ser positivo");
        }
        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
        this.precioCentavos = precioCentavos;
    }

    public String codigo() {
        return codigo;
    }

    public String nombre() {
        return nombre;
    }

    public long precioCentavos() {
        return precioCentavos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductoCatalogo that)) return false;
        return codigo.equals(that.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}
