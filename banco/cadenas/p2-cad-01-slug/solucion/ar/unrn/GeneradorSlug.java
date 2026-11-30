package ar.unrn;

import java.text.Normalizer;
import java.util.Locale;

public class GeneradorSlug {
    public static String aSlug(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Texto vacío");
        }
        String norm = Normalizer.normalize(texto.toLowerCase(Locale.ROOT), Normalizer.Form.NFD)
            .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        String slug = norm.replaceAll("[^a-z0-9]+", "-")
            .replaceAll("^-+|-+$", "");
        if (slug.isEmpty()) {
            throw new IllegalArgumentException("El texto no contiene caracteres alfanuméricos");
        }
        return slug;
    }
}
