package ar.unrn;

import java.util.regex.Pattern;

public class ValidadorPatentes {
    private static final Pattern PATENTE_ANTERIOR = Pattern.compile("^[A-Z]{3}[0-9]{3}$");
    private static final Pattern PATENTE_MERCOSUR = Pattern.compile("^[A-Z]{2}[0-9]{3}[A-Z]{2}$");

    public static String normalizar(String patente) {
        if (patente == null || patente.isBlank()) {
            throw new IllegalArgumentException("La patente no puede ser nula ni vacía");
        }
        return patente.replace("-", "").replace(" ", "").toUpperCase();
    }

    public static boolean esValida(String patente) {
        if (patente == null || patente.isBlank()) {
            return false;
        }
        String norm = normalizar(patente);
        return PATENTE_ANTERIOR.matcher(norm).matches() || PATENTE_MERCOSUR.matcher(norm).matches();
    }

    public static String tipoPatente(String patente) {
        if (!esValida(patente)) {
            throw new IllegalArgumentException("Patente inválida: " + patente);
        }
        String norm = normalizar(patente);
        return PATENTE_ANTERIOR.matcher(norm).matches() ? "ANTERIOR" : "MERCOSUR";
    }
}
