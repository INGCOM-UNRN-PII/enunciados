package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidadorTags {
    private static boolean esNombreValido(String nombre) {
        if (nombre.isEmpty()) return false;
        for (int i = 0; i < nombre.length(); i++) {
            char c = nombre.charAt(i);
            if (Character.isWhitespace(c) || c == '<' || c == '>' || c == '/') {
                return false;
            }
        }
        return true;
    }

    public static boolean sonTagsBalanceados(String xml) {
        if (xml == null) {
            throw new IllegalArgumentException("El texto XML no puede ser nulo");
        }
        Deque<String> pila = new ArrayDeque<>();
        int i = 0;
        int n = xml.length();
        while (i < n) {
            char c = xml.charAt(i);
            if (c == '>') {
                return false;
            }
            if (c == '<') {
                int cierre = xml.indexOf('>', i + 1);
                if (cierre < 0) return false;
                String contenido = xml.substring(i + 1, cierre);
                if (contenido.isEmpty()) return false;
                if (contenido.startsWith("/")) {
                    String nombre = contenido.substring(1);
                    if (!esNombreValido(nombre) || pila.isEmpty() || !pila.pop().equals(nombre)) {
                        return false;
                    }
                } else if (contenido.endsWith("/")) {
                    String nombre = contenido.substring(0, contenido.length() - 1);
                    if (!esNombreValido(nombre)) return false;
                } else {
                    if (!esNombreValido(contenido)) return false;
                    pila.push(contenido);
                }
                i = cierre + 1;
            } else {
                i++;
            }
        }
        return pila.isEmpty();
    }
}
