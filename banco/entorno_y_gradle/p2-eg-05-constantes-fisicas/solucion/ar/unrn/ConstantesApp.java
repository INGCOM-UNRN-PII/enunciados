package ar.unrn;

public class ConstantesApp {
    public static final double GRAVEDAD_TIERRA = 9.80665;
    public static final long VELOCIDAD_LUZ = 299_792_458L;
    public static final double CERO_ABSOLUTO_C = -273.15;

    public static double pesoEnTierra(double masaKg) {
        if (masaKg < 0) {
            throw new IllegalArgumentException("La masa no puede ser negativa");
        }
        return masaKg * GRAVEDAD_TIERRA;
    }

    public static double celsiusAKelvin(double celsius) {
        if (celsius < CERO_ABSOLUTO_C) {
            throw new IllegalArgumentException("Temperatura inferior al cero absoluto");
        }
        return celsius - CERO_ABSOLUTO_C;
    }
}
