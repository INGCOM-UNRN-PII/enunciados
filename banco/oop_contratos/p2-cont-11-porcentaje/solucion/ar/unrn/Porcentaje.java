package ar.unrn;

import java.util.Objects;

public final class Porcentaje {
    private static final int MAX_BPS = 10_000;
    private final int bps;

    private Porcentaje(int bps) {
        if (bps < 0 || bps > MAX_BPS) {
            throw new IllegalArgumentException("Puntos básicos fuera de rango [0..10000]: " + bps);
        }
        this.bps = bps;
    }

    public static Porcentaje dePuntosBasicos(int bps) {
        return new Porcentaje(bps);
    }

    public static Porcentaje deEntero(int porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("Porcentaje fuera de rango [0..100]: " + porcentaje);
        }
        return new Porcentaje(porcentaje * 100);
    }

    public int puntosBasicos() {
        return bps;
    }

    public long aplicarA(long montoCentavos) {
        if (montoCentavos < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }
        return (montoCentavos * bps) / MAX_BPS;
    }

    public Porcentaje complemento() {
        return new Porcentaje(MAX_BPS - bps);
    }

    public Porcentaje sumar(Porcentaje otro) {
        if (otro == null) {
            throw new IllegalArgumentException("El otro porcentaje no puede ser nulo");
        }
        if (this.bps + otro.bps > MAX_BPS) {
            throw new IllegalArgumentException("La suma de porcentajes supera el 100%");
        }
        return new Porcentaje(this.bps + otro.bps);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Porcentaje that)) return false;
        return bps == that.bps;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bps);
    }
}
