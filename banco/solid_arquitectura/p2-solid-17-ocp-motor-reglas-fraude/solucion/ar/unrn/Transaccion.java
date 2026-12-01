package ar.unrn;

public record Transaccion(String id, double monto, int horaDelDia, String paisOrigen) {
    public Transaccion {
        if (id == null || id.isBlank() || paisOrigen == null || paisOrigen.isBlank()) {
            throw new IllegalArgumentException("Datos de transacción inválidos");
        }
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo");
        }
        if (horaDelDia < 0 || horaDelDia > 23) {
            throw new IllegalArgumentException("Hora fuera de rango");
        }
    }
}
