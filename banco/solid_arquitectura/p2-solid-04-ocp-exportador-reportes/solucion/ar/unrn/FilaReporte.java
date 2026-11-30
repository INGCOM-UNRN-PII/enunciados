package ar.unrn;

public record FilaReporte(String concepto, double monto) {
    public FilaReporte {
        if (concepto == null || concepto.isBlank()) {
            throw new IllegalArgumentException("Concepto obligatorio");
        }
    }
}
