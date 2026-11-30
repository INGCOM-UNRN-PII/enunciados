package ar.unrn;
public class CuentaCorriente implements CuentaOperable {
    public CuentaCorriente(String titular, double saldoInicial, double limiteDescubierto) { throw new UnsupportedOperationException("Completar"); }
    @Override public String titular() { throw new UnsupportedOperationException("Completar"); }
    @Override public double saldo() { throw new UnsupportedOperationException("Completar"); }
    @Override public void depositar(double monto) { throw new UnsupportedOperationException("Completar"); }
    @Override public boolean extraer(double monto) { throw new UnsupportedOperationException("Completar"); }
}
