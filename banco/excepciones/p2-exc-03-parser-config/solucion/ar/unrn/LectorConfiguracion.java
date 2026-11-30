package ar.unrn;

import java.util.Map;

public class LectorConfiguracion {
    public static int leerEntero(Map<String, String> config, String clave) throws ConfiguracionException {
        if (config == null || clave == null) {
            throw new ConfiguracionException("Mapa o clave nula");
        }
        String valor = config.get(clave);
        if (valor == null) {
            throw new ConfiguracionException("Falta la clave: " + clave);
        }
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            throw new ConfiguracionException("Valor inválido para clave " + clave, e);
        }
    }

    public static int leerEnteroO(Map<String, String> config, String clave, int valorPorDefecto)
            throws ConfiguracionException {
        if (config == null || clave == null) {
            throw new ConfiguracionException("Mapa o clave nula");
        }
        if (!config.containsKey(clave) || config.get(clave) == null) {
            return valorPorDefecto;
        }
        return leerEntero(config, clave);
    }
}
