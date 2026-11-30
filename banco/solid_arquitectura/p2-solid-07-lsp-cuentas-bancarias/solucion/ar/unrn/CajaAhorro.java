package ar.unrn;

public class CajaAhorro implements CuentaOperable {
    private final String titular;
    private double saldo;

    public CajaAhorro(String titular, double saldoInicial) {
        if (titular == null || titular.isBlank() || saldoInicial < 0) {
            throw new IllegalArgumentException("Datos de cuenta inválidos");
        }
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    @Override public String titular() { return titular; }
    @Override public double saldo() { return saldo; }

    @Override
    public void depositar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("Monto debe ser positivo");
        saldo += monto;
    }

    @Override
    public boolean extraer(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("Monto debe ser positivo");
        if (saldo >= monto) {
            saldo -= monto;
            return true;
        }
        return false;
    }
}
