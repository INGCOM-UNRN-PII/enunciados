package ar.unrn;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public class CalculadoraClasspath {
    public static String construir(List<String> entradas, String separador) {
        if (entradas == null || separador == null || separador.isEmpty()) {
            throw new IllegalArgumentException("Entradas o separador inválidos");
        }
        Set<String> unicas = new LinkedHashSet<>();
        for (String e : entradas) {
            if (e == null || e.isBlank()) {
                throw new IllegalArgumentException("Entrada vacía en classpath");
            }
            unicas.add(e.trim());
        }
        return String.join(separador, unicas);
    }

    public static List<String> dividir(String classpath, String separador) {
        if (classpath == null || separador == null || separador.isEmpty()) {
            throw new IllegalArgumentException("Classpath o separador inválidos");
        }
        Set<String> unicas = new LinkedHashSet<>();
        for (String parte : classpath.split(Pattern.quote(separador), -1)) {
            String limpia = parte.trim();
            if (!limpia.isEmpty()) {
                unicas.add(limpia);
            }
        }
        return List.copyOf(unicas);
    }
}
