package ar.unrn;

public record Estudiante(String legajo, String nombre, double promedio) {
    public Estudiante {
        if (legajo == null || legajo.isBlank() || legajo.contains(",")) {
            throw new IllegalArgumentException("Legajo inválido");
        }
        if (nombre == null || nombre.isBlank() || nombre.contains(",")) {
            throw new IllegalArgumentException("Nombre inválido");
        }
        if (Double.isNaN(promedio) || promedio < 0.0 || promedio > 10.0) {
            throw new IllegalArgumentException("Promedio fuera de rango [0, 10]");
        }
    }
}
