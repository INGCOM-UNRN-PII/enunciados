package ar.unrn;

public class CuentaPlazoFijo implements CuentaConsultable {
    private final String titular;
    private final double capital;
    private final double tasaAnual;

    public CuentaPlazoFijo(String titular, double capital, double tasaAnual) {
        if (titular == null || titular.isBlank() || capital <= 0 || tasaAnual < 0) {
            throw new IllegalArgumentException("Datos inválidos");
        }
        this.titular = titular;
        this.capital = capital;
        this.tasaAnual = tasaAnual;
    }

    @Override public String titular() { return titular; }
    @Override public double saldo() { return capital; }

    public double calcularInteres(int dias) {
        if (dias < 0) throw new IllegalArgumentException("Días negativos");
        return capital * tasaAnual * dias / 365.0;
    }
}
