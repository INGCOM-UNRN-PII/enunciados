package ar.unrn;

public record Transaccion(String id, double monto, int horaDelDia, String paisOrigen) {
    public Transaccion {
        // TODO: validar
    }
}
