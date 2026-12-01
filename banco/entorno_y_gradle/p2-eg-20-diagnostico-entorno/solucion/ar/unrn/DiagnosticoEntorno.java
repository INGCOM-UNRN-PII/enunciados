package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DiagnosticoEntorno {
    public static List<String> diagnosticar(Map<String, String> env) {
        if (env == null) {
            throw new IllegalArgumentException("El mapa de entorno no puede ser nulo");
        }
        List<String> advertencias = new ArrayList<>();
        String javaHome = env.get("JAVA_HOME");
        if (javaHome == null || javaHome.isBlank()) {
            advertencias.add("FALTA_JAVA_HOME");
        }
        String gradleHome = env.get("GRADLE_USER_HOME");
        if (gradleHome == null || gradleHome.isBlank()) {
            advertencias.add("FALTA_GRADLE_USER_HOME");
        }
        String javaOpts = env.get("JAVA_OPTS");
        if (javaOpts != null && !javaOpts.isBlank()) {
            try {
                int xmx = extraerXmxEnMb(javaOpts);
                if (xmx != -1 && xmx < 512) {
                    advertencias.add("XMX_BAJO");
                }
            } catch (IllegalArgumentException e) {
                advertencias.add("XMX_INVALIDO");
            }
        }
        return List.copyOf(advertencias);
    }

    public static int extraerXmxEnMb(String javaOpts) {
        if (javaOpts == null || javaOpts.isBlank()) {
            return -1;
        }
        for (String token : javaOpts.trim().split("\\s+")) {
            if (token.startsWith("-Xmx")) {
                String resto = token.substring(4);
                if (resto.length() < 2) {
                    throw new IllegalArgumentException("Formato -Xmx inválido: " + token);
                }
                char unidad = Character.toLowerCase(resto.charAt(resto.length() - 1));
                String numStr = resto.substring(0, resto.length() - 1);
                int valor;
                try {
                    valor = Integer.parseInt(numStr);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Valor -Xmx inválido: " + token, e);
                }
                if (valor <= 0) {
                    throw new IllegalArgumentException("Valor -Xmx debe ser positivo: " + token);
                }
                if (unidad == 'm') {
                    return valor;
                }
                if (unidad == 'g') {
                    return valor * 1024;
                }
                throw new IllegalArgumentException("Unidad -Xmx no soportada: " + unidad);
            }
        }
        return -1;
    }
}
