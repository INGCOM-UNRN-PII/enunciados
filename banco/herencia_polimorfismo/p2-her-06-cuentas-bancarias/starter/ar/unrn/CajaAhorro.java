package ar.unrn;
public class CajaAhorro extends Cuenta {
    public CajaAhorro(double saldoInicial, int extraccionesGratis) { super(saldoInicial); throw new UnsupportedOperationException("Completar"); }
    @Override public void extraer(double monto) { throw new UnsupportedOperationException("Completar"); }
    @Override public void aplicarCierreMensual() { throw new UnsupportedOperationException("Completar"); }
}
