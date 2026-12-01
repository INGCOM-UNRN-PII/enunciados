package ar.unrn;

import java.util.Objects;

public final class Punto2D {
    private final double x;
    private final double y;

    public Punto2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double x() {
        return x;
    }

    public double y() {
        return y;
    }

    public double distanciaA(Punto2D otro) {
        if (otro == null) {
            throw new IllegalArgumentException("El punto destino no puede ser nulo");
        }
        return Math.hypot(this.x - otro.x, this.y - otro.y);
    }

    public Punto2D trasladar(double dx, double dy) {
        return new Punto2D(x + dx, y + dy);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Punto2D punto2D)) return false;
        return Double.compare(x, punto2D.x) == 0 && Double.compare(y, punto2D.y) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
