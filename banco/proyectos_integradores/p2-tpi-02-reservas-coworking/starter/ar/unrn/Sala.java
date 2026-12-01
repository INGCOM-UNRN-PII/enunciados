package ar.unrn;

public record Sala(String codigo, int capacidad, double tarifaHora) {
    public Sala {
        if (codigo == null || codigo.isBlank() || capacidad <= 0 || tarifaHora <= 0) {
            throw new IllegalArgumentException("Datos de sala inválidos");
        }
    }
}
