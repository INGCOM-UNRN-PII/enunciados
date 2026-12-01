package ar.unrn;

public class Kadane {
    public static int sumaMaximaSubarreglo(int[] datos) {
        return rangoSumaMaxima(datos)[2];
    }

    public static int[] rangoSumaMaxima(int[] datos) {
        if (datos == null || datos.length == 0) {
            throw new IllegalArgumentException("El arreglo no puede ser nulo ni vacío");
        }
        int mejorSuma = datos[0];
        int mejorInicio = 0;
        int mejorFin = 0;

        int sumaActual = datos[0];
        int inicioActual = 0;

        for (int i = 1; i < datos.length; i++) {
            if (sumaActual < 0) {
                sumaActual = datos[i];
                inicioActual = i;
            } else {
                sumaActual += datos[i];
            }
            if (sumaActual > mejorSuma) {
                mejorSuma = sumaActual;
                mejorInicio = inicioActual;
                mejorFin = i;
            }
        }
        return new int[]{mejorInicio, mejorFin, mejorSuma};
    }
}
