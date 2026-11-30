package ar.unrn;
public class CuentaPlazoFijo implements CuentaConsultable {
    public CuentaPlazoFijo(String titular, double capital, double tasaAnual) { throw new UnsupportedOperationException("Completar"); }
    @Override public String titular() { throw new UnsupportedOperationException("Completar"); }
    @Override public double saldo() { throw new UnsupportedOperationException("Completar"); }
    public double calcularInteres(int dias) { throw new UnsupportedOperationException("Completar"); }
}
