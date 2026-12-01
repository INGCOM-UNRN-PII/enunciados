package ar.unrn;

public record Oferta(String postor, double monto) {
    public Oferta {
        if (postor == null || postor.isBlank() || monto <= 0) {
            throw new IllegalArgumentException("Oferta inválida");
        }
    }
}
