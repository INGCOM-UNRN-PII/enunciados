package ar.unrn;
public class CuentaCorriente extends Cuenta {
    public CuentaCorriente(double saldoInicial, double descubierto) { super(saldoInicial); throw new UnsupportedOperationException("Completar"); }
    @Override public void extraer(double monto) { throw new UnsupportedOperationException("Completar"); }
    @Override public void aplicarCierreMensual() { throw new UnsupportedOperationException("Completar"); }
}
