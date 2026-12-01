package ar.unrn;

public class ConversorUnidades {
    private static final double CERO_ABSOLUTO_C = -273.15;

    public double celsiusAKelvin(double c) {
        if (c < CERO_ABSOLUTO_C) {
            throw new IllegalArgumentException("Temperatura debajo del cero absoluto");
        }
        return c + 273.15;
    }

    public double kelvinACelsius(double k) {
        if (k < 0) {
            throw new IllegalArgumentException("Kelvin no puede ser negativo");
        }
        return k - 273.15;
    }

    public double celsiusAFahrenheit(double c) {
        if (c < CERO_ABSOLUTO_C) {
            throw new IllegalArgumentException("Temperatura debajo del cero absoluto");
        }
        return c * 9.0 / 5.0 + 32.0;
    }

    public double kilometrosAMillas(double km) {
        if (km < 0) {
            throw new IllegalArgumentException("La distancia no puede ser negativa");
        }
        return km * 0.621371;
    }
}
