package ar.unrn;

public class CajaAhorro extends Cuenta {
    private static final double COMISION_EXTRA = 100.0;
    private final int extraccionesGratis;
    private int extraccionesMes = 0;

    public CajaAhorro(double saldoInicial, int extraccionesGratis) {
        super(saldoInicial);
        if (extraccionesGratis < 0) throw new IllegalArgumentException("Límite negativo");
        this.extraccionesGratis = extraccionesGratis;
    }

    @Override
    public void extraer(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("Monto positivo");
        double comision = (extraccionesMes >= extraccionesGratis) ? COMISION_EXTRA : 0.0;
        if (saldo < monto + comision) {
            throw new IllegalStateException("Saldo insuficiente");
        }
        saldo -= (monto + comision);
        extraccionesMes++;
    }

    @Override
    public void aplicarCierreMensual() {
        extraccionesMes = 0;
        saldo *= 1.01;
    }
}
