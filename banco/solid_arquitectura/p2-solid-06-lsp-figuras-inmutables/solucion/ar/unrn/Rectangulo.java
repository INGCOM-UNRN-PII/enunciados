package ar.unrn;

public class Rectangulo implements Figura {
    private final double ancho;
    private final double alto;

    public Rectangulo(double ancho, double alto) {
        if (ancho <= 0 || alto <= 0) throw new IllegalArgumentException("Dimensiones positivas requeridas");
        this.ancho = ancho;
        this.alto = alto;
    }

    public double ancho() { return ancho; }
    public double alto() { return alto; }
    @Override public double area() { return ancho * alto; }
    @Override public double perimetro() { return 2 * (ancho + alto); }
}
