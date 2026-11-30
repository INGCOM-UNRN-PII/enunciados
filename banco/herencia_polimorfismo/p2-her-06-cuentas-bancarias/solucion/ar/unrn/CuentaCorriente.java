package ar.unrn;

public class CuentaCorriente extends Cuenta {
    private final double descubierto;

    public CuentaCorriente(double saldoInicial, double descubierto) {
        super(saldoInicial);
        if (descubierto < 0) throw new IllegalArgumentException("Descubierto negativo");
        this.descubierto = descubierto;
    }

    @Override
    public void extraer(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("Monto positivo");
        if (saldo - monto < -descubierto) {
            throw new IllegalStateException("Supera el límite de descubierto");
        }
        saldo -= monto;
    }

    @Override
    public void aplicarCierreMensual() {
        if (saldo < 0) {
            saldo += saldo * 0.05;
        }
    }
}
