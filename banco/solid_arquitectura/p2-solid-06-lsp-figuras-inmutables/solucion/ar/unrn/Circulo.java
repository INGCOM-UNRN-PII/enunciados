package ar.unrn;

public class Circulo implements Figura {
    private final double radio;

    public Circulo(double radio) {
        if (radio <= 0) throw new IllegalArgumentException("Radio positivo requerido");
        this.radio = radio;
    }

    public double radio() { return radio; }
    @Override public double area() { return Math.PI * radio * radio; }
    @Override public double perimetro() { return 2 * Math.PI * radio; }
}
