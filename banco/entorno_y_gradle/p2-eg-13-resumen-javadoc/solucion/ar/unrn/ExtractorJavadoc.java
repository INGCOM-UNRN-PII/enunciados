package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class ExtractorJavadoc {
    public static String limpiarComentario(String bloqueJavadoc) {
        if (bloqueJavadoc == null) {
            throw new IllegalArgumentException("Bloque nulo");
        }
        int inicio = bloqueJavadoc.indexOf("/**");
        int fin = bloqueJavadoc.lastIndexOf("*/");
        if (inicio < 0 || fin < inicio + 3) {
            throw new IllegalArgumentException("No es un bloque Javadoc válido");
        }
        String cuerpo = bloqueJavadoc.substring(inicio + 3, fin);
        String[] lineas = cuerpo.split("\\R");
        List<String> limpias = new ArrayList<>();
        for (String linea : lineas) {
            String t = linea.trim();
            if (t.startsWith("*")) {
                t = t.substring(1).trim();
            }
            if (!t.isEmpty()) {
                limpias.add(t);
            }
        }
        return String.join("\n", limpias);
    }
}
