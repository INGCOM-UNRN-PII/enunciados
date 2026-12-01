package ar.unrn;

public class ProcesadorPagos {
    private double saldo;
    private final boolean bloqueada;

    public ProcesadorPagos(double saldoInicial, boolean bloqueada) {
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        this.saldo = saldoInicial;
        this.bloqueada = bloqueada;
    }

    public void pagar(double monto) throws FondosInsuficientesException {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo");
        }
        if (bloqueada) {
            throw new CuentaBloqueadaException("La cuenta se encuentra bloqueada");
        }
        if (monto > saldo) {
            throw new FondosInsuficientesException("Fondos insuficientes para pagar " + monto);
        }
        saldo -= monto;
    }

    public boolean intentarPagoSeguro(double monto) {
        try {
            pagar(monto);
            return true;
        } catch (FondosInsuficientesException e) {
            return false;
        }
    }

    public double saldo() {
        return saldo;
    }
}
