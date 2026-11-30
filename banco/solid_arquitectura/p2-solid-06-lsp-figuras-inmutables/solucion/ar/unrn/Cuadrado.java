package ar.unrn;

public class Cuadrado implements Figura {
    private final double lado;

    public Cuadrado(double lado) {
        if (lado <= 0) throw new IllegalArgumentException("Lado positivo requerido");
        this.lado = lado;
    }

    public double lado() { return lado; }
    @Override public double area() { return lado * lado; }
    @Override public double perimetro() { return 4 * lado; }
}
