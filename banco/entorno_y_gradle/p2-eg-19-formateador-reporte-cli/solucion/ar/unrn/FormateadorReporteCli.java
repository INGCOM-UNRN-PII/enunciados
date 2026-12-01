package ar.unrn;

import java.util.Locale;

public class FormateadorReporteCli {
    public static String barraProgreso(int completadas, int total, int ancho) {
        if (total <= 0 || completadas < 0 || completadas > total || ancho < 1) {
            throw new IllegalArgumentException("Parámetros de barra inválidos");
        }
        int llenos = (int) (((long) completadas * ancho) / total);
        int vacios = ancho - llenos;
        int porcentaje = (int) (((long) completadas * 100) / total);
        return "[" + "#".repeat(llenos) + "-".repeat(vacios) + "] " + porcentaje + "%";
    }

    public static String formatearDuracion(long milisegundos) {
        if (milisegundos < 0) {
            throw new IllegalArgumentException("Duración negativa");
        }
        if (milisegundos < 1000) {
            return milisegundos + "ms";
        }
        if (milisegundos < 60_000) {
            return String.format(Locale.ROOT, "%.1fs", milisegundos / 1000.0);
        }
        long totalSeg = milisegundos / 1000;
        long min = totalSeg / 60;
        long seg = totalSeg % 60;
        return min + "m " + seg + "s";
    }
}
