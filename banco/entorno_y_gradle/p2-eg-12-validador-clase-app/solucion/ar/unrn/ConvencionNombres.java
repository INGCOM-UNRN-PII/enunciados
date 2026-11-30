package ar.unrn;

public class ConvencionNombres {
    public static boolean esNombreClaseValido(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            return false;
        }
        char primero = nombre.charAt(0);
        if (primero < 'A' || primero > 'Z') {
            return false;
        }
        for (int i = 1; i < nombre.length(); i++) {
            char c = nombre.charAt(i);
            boolean valido = (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9');
            if (!valido) {
                return false;
            }
        }
        return true;
    }

    public static boolean esClasePrincipalApp(String nombre) {
        return esNombreClaseValido(nombre) && nombre.length() > 3 && nombre.endsWith("App");
    }
}
