package ar.unrn;

import java.util.Objects;

public final class Fraccion {
    private final int numerador;
    private final int denominador;

    public Fraccion(int numerador, int denominador) {
        if (denominador == 0) {
            throw new IllegalArgumentException("El denominador no puede ser cero");
        }
        if (denominador < 0) {
            numerador = -numerador;
            denominador = -denominador;
        }
        int mcd = mcd(Math.abs(numerador), denominador);
        this.numerador = numerador / mcd;
        this.denominador = denominador / mcd;
    }

    private static int mcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a == 0 ? 1 : a;
    }

    public int numerador() { return numerador; }
    public int denominador() { return denominador; }

    public Fraccion sumar(Fraccion otra) {
        Objects.requireNonNull(otra);
        return new Fraccion(this.numerador * otra.denominador + otra.numerador * this.denominador,
                this.denominador * otra.denominador);
    }

    public Fraccion restar(Fraccion otra) {
        Objects.requireNonNull(otra);
        return new Fraccion(this.numerador * otra.denominador - otra.numerador * this.denominador,
                this.denominador * otra.denominador);
    }

    public Fraccion multiplicar(Fraccion otra) {
        Objects.requireNonNull(otra);
        return new Fraccion(this.numerador * otra.numerador, this.denominador * otra.denominador);
    }

    public Fraccion dividir(Fraccion otra) {
        Objects.requireNonNull(otra);
        if (otra.numerador == 0) {
            throw new IllegalArgumentException("No se puede dividir por cero");
        }
        return new Fraccion(this.numerador * otra.denominador, this.denominador * otra.numerador);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Fraccion fraccion)) return false;
        return numerador == fraccion.numerador && denominador == fraccion.denominador;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numerador, denominador);
    }
}
