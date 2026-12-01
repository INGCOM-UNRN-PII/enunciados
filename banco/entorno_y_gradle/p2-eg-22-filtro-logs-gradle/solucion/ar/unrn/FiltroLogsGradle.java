package ar.unrn;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class FiltroLogsGradle {
    public enum Nivel { DEBUG, INFO, WARN, ERROR }

    private static Nivel detectarNivel(String linea) {
        if (linea == null) return null;
        for (Nivel n : Nivel.values()) {
            if (linea.startsWith("[" + n.name() + "] ")) {
                return n;
            }
        }
        return null;
    }

    public static List<String> filtrar(List<String> lineas, Nivel minimo) {
        if (lineas == null || minimo == null) {
            throw new IllegalArgumentException("Parámetros nulos");
        }
        List<String> salida = new ArrayList<>();
        for (String linea : lineas) {
            Nivel n = detectarNivel(linea);
            if (n != null && n.ordinal() >= minimo.ordinal()) {
                salida.add(linea);
            }
        }
        return List.copyOf(salida);
    }

    public static List<String> erroresUnicos(List<String> lineas) {
        if (lineas == null) {
            throw new IllegalArgumentException("Lista nula");
        }
        Set<String> unicos = new LinkedHashSet<>();
        for (String linea : lineas) {
            if (linea != null && linea.startsWith("[ERROR] ")) {
                unicos.add(linea.substring("[ERROR] ".length()));
            }
        }
        return List.copyOf(unicos);
    }
}
