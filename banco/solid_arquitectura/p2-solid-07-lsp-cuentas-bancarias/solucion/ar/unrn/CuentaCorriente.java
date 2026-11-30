package ar.unrn;

public class CuentaCorriente implements CuentaOperable {
    private final String titular;
    private double saldo;
    private final double limiteDescubierto;

    public CuentaCorriente(String titular, double saldoInicial, double limiteDescubierto) {
        if (titular == null || titular.isBlank() || limiteDescubierto < 0) {
            throw new IllegalArgumentException("Datos de cuenta inválidos");
        }
        this.titular = titular;
        this.saldo = saldoInicial;
        this.limiteDescubierto = limiteDescubierto;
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
        if (saldo + limiteDescubierto >= monto) {
            saldo -= monto;
            return true;
        }
        return false;
    }
}
