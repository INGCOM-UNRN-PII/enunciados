package ar.unrn;
public abstract class Envio {
    protected final double pesoKg;
    protected Envio(double pesoKg) {
        if (pesoKg <= 0) throw new IllegalArgumentException("Peso positivo");
        this.pesoKg = pesoKg;
    }
    public abstract double calcularCosto();
    public abstract int diasEstimados();
}
