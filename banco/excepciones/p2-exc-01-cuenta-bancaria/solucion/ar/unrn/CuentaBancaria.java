package ar.unrn;

public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double saldoInicial) {
        if (saldoInicial < 0) {
            throw new MontoInvalidoException("Saldo inicial negativo");
        }
        this.saldo = saldoInicial;
    }

    public double saldo() {
        return saldo;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            throw new MontoInvalidoException("El monto a depositar debe ser positivo");
        }
        saldo += monto;
    }

    public void extraer(double monto) throws SaldoInsuficienteException {
        if (monto <= 0) {
            throw new MontoInvalidoException("El monto a extraer debe ser positivo");
        }
        if (monto > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
        saldo -= monto;
    }

    public void transferirA(CuentaBancaria destino, double monto) throws SaldoInsuficienteException {
        if (destino == null) {
            throw new IllegalArgumentException("Cuenta destino nula");
        }
        extraer(monto);
        destino.depositar(monto);
    }
}
