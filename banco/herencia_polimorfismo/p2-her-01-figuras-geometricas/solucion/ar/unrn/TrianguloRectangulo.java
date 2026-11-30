package ar.unrn;

public class TrianguloRectangulo extends Figura {
    private final double base;
    private final double altura;

    public TrianguloRectangulo(double base, double altura) {
        if (base <= 0 || altura <= 0) throw new IllegalArgumentException("Catetos positivos");
        this.base = base;
        this.altura = altura;
    }

    @Override public double area() { return (base * altura) / 2.0; }
    @Override public double perimetro() { return base + altura + Math.hypot(base, altura); }
    @Override public String nombre() { return "Triángulo Rectángulo"; }
}
