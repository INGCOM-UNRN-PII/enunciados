package ar.unrn;

public class CajaRegistradora {
    private boolean abierta;
    private double saldo;
    private int operaciones;

    public CajaRegistradora() {
        this.abierta = false;
        this.saldo = 0.0;
        this.operaciones = 0;
    }

    public void abrir(double fondoInicial) {
        if (abierta) {
            throw new IllegalStateException("La caja ya está abierta");
        }
        if (fondoInicial < 0) {
            throw new IllegalArgumentException("El fondo inicial no puede ser negativo");
        }
        this.abierta = true;
        this.saldo = fondoInicial;
        this.operaciones = 0;
    }

    public void registrarVenta(double monto) {
        exigirAbierta();
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto de venta debe ser positivo");
        }
        this.saldo += monto;
        this.operaciones++;
    }

    public void registrarDevolucion(double monto) {
        exigirAbierta();
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto de devolución debe ser positivo");
        }
        if (monto > saldo) {
            throw new IllegalStateException("Saldo insuficiente para devolución");
        }
        this.saldo -= monto;
        this.operaciones++;
    }

    public double cerrar() {
        exigirAbierta();
        double saldoFinal = this.saldo;
        this.abierta = false;
        this.saldo = 0.0;
        return saldoFinal;
    }

    public boolean estaAbierta() {
        return abierta;
    }

    public double saldoActual() {
        return saldo;
    }

    public int cantidadOperaciones() {
        return operaciones;
    }

    private void exigirAbierta() {
        if (!abierta) {
            throw new IllegalStateException("La caja está cerrada");
        }
    }
}
