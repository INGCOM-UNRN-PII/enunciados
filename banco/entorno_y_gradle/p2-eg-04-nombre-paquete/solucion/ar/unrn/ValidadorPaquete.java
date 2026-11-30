package ar.unrn;

import java.util.Set;

public class ValidadorPaquete {
    private static final Set<String> RESERVADAS = Set.of(
        "class", "int", "public", "static", "void", "return", "package", "import"
    );

    public static boolean esPaqueteValido(String nombrePaquete) {
        if (nombrePaquete == null || nombrePaquete.isEmpty()
                || nombrePaquete.startsWith(".") || nombrePaquete.endsWith(".")) {
            return false;
        }
        String[] segmentos = nombrePaquete.split("\\.", -1);
        for (String seg : segmentos) {
            if (seg.isEmpty() || RESERVADAS.contains(seg)) {
                return false;
            }
            char primero = seg.charAt(0);
            if (!((primero >= 'a' && primero <= 'z') || primero == '_')) {
                return false;
            }
            for (int i = 1; i < seg.length(); i++) {
                char c = seg.charAt(i);
                if (!((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '_')) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String rutaRelativa(String nombrePaquete) {
        if (!esPaqueteValido(nombrePaquete)) {
            throw new IllegalArgumentException("Nombre de paquete inválido: " + nombrePaquete);
        }
        return nombrePaquete.replace('.', '/');
    }
}
