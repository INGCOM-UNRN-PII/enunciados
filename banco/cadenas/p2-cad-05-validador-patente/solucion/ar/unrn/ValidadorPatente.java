package ar.unrn;

import java.util.Locale;
import java.util.regex.Pattern;

public class ValidadorPatente {
    private static final Pattern PATENTE = Pattern.compile("^([A-Z]{3}\\d{3}|[A-Z]{2}\\d{3}[A-Z]{2})$");

    public static boolean esPatenteArgentinaValida(String patente) {
        if (patente == null) {
            return false;
        }
        String limpia = patente.replaceAll("\\s+", "").toUpperCase(Locale.ROOT);
        return PATENTE.matcher(limpia).matches();
    }

    public static String normalizar(String patente) {
        if (!esPatenteArgentinaValida(patente)) {
            throw new IllegalArgumentException("Patente inválida: " + patente);
        }
        return patente.replaceAll("\\s+", "").toUpperCase(Locale.ROOT);
    }
}
