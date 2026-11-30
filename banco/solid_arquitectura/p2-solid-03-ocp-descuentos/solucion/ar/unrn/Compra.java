package ar.unrn;

public class Compra {
    private final double montoBase;
    private final int cantidadUnidades;

    public Compra(double montoBase, int cantidadUnidades) {
        if (montoBase < 0 || cantidadUnidades <= 0) {
            throw new IllegalArgumentException("Datos de compra inválidos");
        }
        this.montoBase = montoBase;
        this.cantidadUnidades = cantidadUnidades;
    }

    public double montoBase() { return montoBase; }
    public int cantidadUnidades() { return cantidadUnidades; }
}
