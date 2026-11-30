package ar.unrn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ConsultaSql {
    private final String tabla;
    private final List<String> columnas;
    private final List<String> condiciones;
    private final String orden;
    private final Integer limite;

    private ConsultaSql(Builder b) {
        this.tabla = b.tabla;
        this.columnas = List.copyOf(b.columnas);
        this.condiciones = List.copyOf(b.condiciones);
        this.orden = b.orden;
        this.limite = b.limite;
    }

    public static Builder desde(String tabla) {
        return new Builder(tabla);
    }

    public String toSql() {
        String cols = columnas.isEmpty() ? "*" : String.join(", ", columnas);
        StringBuilder sb = new StringBuilder("SELECT ").append(cols).append(" FROM ").append(tabla);
        if (!condiciones.isEmpty()) {
            sb.append(" WHERE ").append(String.join(" AND ", condiciones));
        }
        if (orden != null) {
            sb.append(" ORDER BY ").append(orden);
        }
        if (limite != null) {
            sb.append(" LIMIT ").append(limite);
        }
        return sb.toString();
    }

    public static class Builder {
        private final String tabla;
        private final List<String> columnas = new ArrayList<>();
        private final List<String> condiciones = new ArrayList<>();
        private String orden;
        private Integer limite;

        private Builder(String tabla) {
            if (tabla == null || tabla.isBlank()) {
                throw new IllegalArgumentException("La tabla es obligatoria");
            }
            this.tabla = tabla.trim();
        }

        public Builder seleccionar(String... cols) {
            if (cols != null) {
                Arrays.stream(cols).filter(c -> c != null && !c.isBlank()).forEach(columnas::add);
            }
            return this;
        }

        public Builder donde(String condicion) {
            if (condicion == null || condicion.isBlank()) {
                throw new IllegalArgumentException("Condición inválida");
            }
            condiciones.add(condicion.trim());
            return this;
        }

        public Builder ordenarPor(String columna) {
            if (columna == null || columna.isBlank()) {
                throw new IllegalArgumentException("Columna de orden inválida");
            }
            this.orden = columna.trim();
            return this;
        }

        public Builder limite(int limite) {
            if (limite <= 0) {
                throw new IllegalArgumentException("El límite debe ser positivo");
            }
            this.limite = limite;
            return this;
        }

        public ConsultaSql construir() {
            return new ConsultaSql(this);
        }
    }
}
