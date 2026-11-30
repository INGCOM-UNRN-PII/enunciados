package ar.unrn;

public class ConsultaSql {
    private ConsultaSql() {}

    public static Builder desde(String tabla) {
        throw new UnsupportedOperationException("Completar");
    }

    public String toSql() {
        throw new UnsupportedOperationException("Completar");
    }

    public static class Builder {
        public Builder seleccionar(String... columnas) { throw new UnsupportedOperationException("Completar"); }
        public Builder donde(String condicion) { throw new UnsupportedOperationException("Completar"); }
        public Builder ordenarPor(String columna) { throw new UnsupportedOperationException("Completar"); }
        public Builder limite(int limite) { throw new UnsupportedOperationException("Completar"); }
        public ConsultaSql construir() { throw new UnsupportedOperationException("Completar"); }
    }
}
