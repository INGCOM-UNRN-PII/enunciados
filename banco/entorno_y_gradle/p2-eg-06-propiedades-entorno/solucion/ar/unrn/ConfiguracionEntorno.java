package ar.unrn;

public class ConfiguracionEntorno {
    public static int resolverPuerto(String valorPropiedad, int puertoPorDefecto) {
        if (puertoPorDefecto < 1 || puertoPorDefecto > 65535) {
            throw new IllegalArgumentException("Puerto por defecto fuera de rango");
        }
        if (valorPropiedad == null || valorPropiedad.isBlank()) {
            return puertoPorDefecto;
        }
        int puerto;
        try {
            puerto = Integer.parseInt(valorPropiedad.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Puerto no numérico", e);
        }
        if (puerto < 1 || puerto > 65535) {
            throw new IllegalArgumentException("Puerto fuera de rango: " + puerto);
        }
        return puerto;
    }

    public static boolean esModoProduccion(String perfil) {
        if (perfil == null) {
            return false;
        }
        String p = perfil.trim().toLowerCase();
        return p.equals("prod") || p.equals("produccion");
    }
}
