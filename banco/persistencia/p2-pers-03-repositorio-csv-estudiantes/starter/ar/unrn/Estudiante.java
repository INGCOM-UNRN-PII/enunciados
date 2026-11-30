package ar.unrn;

public record Estudiante(String legajo, String nombre, double promedio) {
    public Estudiante {
        throw new UnsupportedOperationException("Completar");
    }
}
