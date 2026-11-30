package ar.unrn;
public interface CuentaOperable extends CuentaConsultable {
    void depositar(double monto);
    boolean extraer(double monto);
}
