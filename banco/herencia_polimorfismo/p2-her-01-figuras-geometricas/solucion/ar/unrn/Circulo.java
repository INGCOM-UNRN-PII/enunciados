package ar.unrn;

public class Circulo extends Figura {
    private final double radio;

    public Circulo(double radio) {
        if (radio <= 0) throw new IllegalArgumentException("El radio debe ser positivo");
        this.radio = radio;
    }

    @Override public double area() { return Math.PI * radio * radio; }
    @Override public double perimetro() { return 2 * Math.PI * radio; }
    @Override public String nombre() { return "Círculo"; }
}
