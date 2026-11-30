package ar.unrn;

import java.util.Objects;

public final class Temperatura {
    private static final double CERO_ABSOLUTO_C = -273.15;
    private final double celsius;

    private Temperatura(double celsius) {
        if (Double.isNaN(celsius) || celsius < CERO_ABSOLUTO_C - 1e-9) {
            throw new IllegalArgumentException("Temperatura por debajo del cero absoluto");
        }
        this.celsius = (celsius == 0.0) ? 0.0 : celsius;
    }

    public static Temperatura deCelsius(double c) {
        return new Temperatura(c);
    }

    public static Temperatura deKelvin(double k) {
        return new Temperatura(k + CERO_ABSOLUTO_C);
    }

    public static Temperatura deFahrenheit(double f) {
        return new Temperatura((f - 32.0) * 5.0 / 9.0);
    }

    public double enCelsius() { return celsius; }
    public double enKelvin() { return celsius - CERO_ABSOLUTO_C; }
    public double enFahrenheit() { return (celsius * 9.0 / 5.0) + 32.0; }

    public Temperatura sumarCelsius(double delta) {
        return new Temperatura(this.celsius + delta);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Temperatura that)) return false;
        return Double.compare(that.celsius, celsius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(celsius);
    }
}
