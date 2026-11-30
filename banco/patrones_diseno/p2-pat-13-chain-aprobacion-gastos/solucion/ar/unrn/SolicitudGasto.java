package ar.unrn;

public record SolicitudGasto(String concepto, double monto) {
    public SolicitudGasto {
        if (concepto == null || concepto.isBlank() || monto <= 0) {
            throw new IllegalArgumentException("Solicitud de gasto inválida");
        }
    }
}
