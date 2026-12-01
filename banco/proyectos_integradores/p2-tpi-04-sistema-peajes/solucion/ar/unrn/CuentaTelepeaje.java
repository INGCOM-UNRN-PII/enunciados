package ar.unrn;

public class CuentaTelepeaje {
    private final String patente;
    private final CategoriaVehiculo categoria;
    private double saldo;

    public CuentaTelepeaje(String patente, CategoriaVehiculo categoria, double saldoInicial) {
        if (patente == null || patente.isBlank() || categoria == null || saldoInicial < 0) {
            throw new IllegalArgumentException("Datos de cuenta inválidos");
        }
        this.patente = patente;
        this.categoria = categoria;
        this.saldo = saldoInicial;
    }

    public void recargar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo");
        }
        this.saldo += monto;
    }

    void debitar(double monto) {
        if (this.saldo < monto) {
            throw new SaldoInsuficienteException("Saldo insuficiente para patente " + patente);
        }
        this.saldo -= monto;
    }

    public double saldo() {
        return saldo;
    }

    public CategoriaVehiculo categoria() {
        return categoria;
    }

    public String patente() {
        return patente;
    }
}
