package ar.unrn;

public abstract class Cuenta {
    protected double saldo;
    protected Cuenta(double saldoInicial) {
        if (saldoInicial < 0) throw new IllegalArgumentException("Saldo inicial negativo");
        this.saldo = saldoInicial;
    }
    public void depositar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("Monto positivo");
        saldo += monto;
    }
    public double saldo() { return saldo; }
    public abstract void extraer(double monto);
    public abstract void aplicarCierreMensual();
}
