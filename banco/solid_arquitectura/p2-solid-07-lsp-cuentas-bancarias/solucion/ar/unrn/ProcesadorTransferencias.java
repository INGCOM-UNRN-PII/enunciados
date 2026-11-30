package ar.unrn;

public class ProcesadorTransferencias {
    public boolean transferir(CuentaOperable origen, CuentaOperable destino, double monto) {
        if (origen == null || destino == null || monto <= 0) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        if (origen.extraer(monto)) {
            destino.depositar(monto);
            return true;
        }
        return false;
    }
}
