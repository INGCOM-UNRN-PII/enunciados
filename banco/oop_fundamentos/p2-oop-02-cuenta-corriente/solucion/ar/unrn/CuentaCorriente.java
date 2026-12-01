package ar.unrn;

public class CuentaCorriente {
    private final String titular;
    private double saldo;
    private final double limiteDescubierto;

    public CuentaCorriente(String titular, double saldoInicial, double limiteDescubierto) {
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("El titular es obligatorio");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        if (limiteDescubierto < 0) {
            throw new IllegalArgumentException("El límite de descubierto no puede ser negativo");
        }
        this.titular = titular.trim();
        this.saldo = saldoInicial;
        this.limiteDescubierto = limiteDescubierto;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a depositar debe ser positivo");
        }
        this.saldo += monto;
    }

    public void extraer(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a extraer debe ser positivo");
        }
        if (monto > saldo + limiteDescubierto) {
            throw new IllegalStateException("Fondos y descubierto insuficientes");
        }
        this.saldo -= monto;
    }

    public double saldo() {
        return saldo;
    }

    public double limiteDescubierto() {
        return limiteDescubierto;
    }

    public String titular() {
        return titular;
    }

    public double disponibleTotal() {
        return saldo + limiteDescubierto;
    }

    public boolean estaEnDescubierto() {
        return saldo < 0;
    }
}
