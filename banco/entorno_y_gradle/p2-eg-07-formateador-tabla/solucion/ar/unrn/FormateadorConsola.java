package ar.unrn;

public class FormateadorConsola {
    public static String formatearFila(String nombre, int nota) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre inválido");
        }
        if (nota != -1 && (nota < 0 || nota > 10)) {
            throw new IllegalArgumentException("Nota fuera de rango: " + nota);
        }
        String limpio = nombre.trim();
        if (limpio.length() > 20) {
            limpio = limpio.substring(0, 20);
        }
        String notaStr = (nota == -1) ? "N/A" : String.valueOf(nota);
        return String.format("%-20s | %3s", limpio, notaStr);
    }

    public static String separador(int ancho, char simbolo) {
        if (ancho < 0) {
            throw new IllegalArgumentException("Ancho negativo");
        }
        return String.valueOf(simbolo).repeat(ancho);
    }
}
