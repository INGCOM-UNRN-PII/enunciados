package ar.unrn;

import java.util.Locale;

public class CronometroFormato {
    public static String formatearDuracionMs(long milisegundos) {
        if (milisegundos < 0) {
            throw new IllegalArgumentException("Duración negativa");
        }
        if (milisegundos < 1000) {
            return milisegundos + "ms";
        }
        if (milisegundos < 60_000) {
            return String.format(Locale.US, "%.2fs", milisegundos / 1000.0);
        }
        long totalSeg = milisegundos / 1000;
        long min = totalSeg / 60;
        long seg = totalSeg % 60;
        return min + "m " + seg + "s";
    }
}
