package ar.unrn;

public record Turno(String paciente, int prioridad) {
    public Turno {
        if (paciente == null || paciente.isBlank()) {
            throw new IllegalArgumentException("El nombre del paciente es obligatorio");
        }
        if (prioridad <= 0) {
            throw new IllegalArgumentException("La prioridad debe ser positiva");
        }
    }
}
