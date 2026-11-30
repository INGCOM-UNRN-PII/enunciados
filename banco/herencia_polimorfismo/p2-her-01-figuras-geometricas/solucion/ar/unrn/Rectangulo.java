package ar.unrn;

public class Rectangulo extends Figura {
    private final double base;
    private final double altura;

    public Rectangulo(double base, double altura) {
        if (base <= 0 || altura <= 0) throw new IllegalArgumentException("Lados positivos");
        this.base = base;
        this.altura = altura;
    }

    @Override public double area() { return base * altura; }
    @Override public double perimetro() { return 2 * (base + altura); }
    @Override public String nombre() { return "Rectángulo"; }
}
