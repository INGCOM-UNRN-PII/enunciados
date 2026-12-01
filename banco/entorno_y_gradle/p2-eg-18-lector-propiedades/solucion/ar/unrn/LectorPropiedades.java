package ar.unrn;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Properties;

public class LectorPropiedades {
    private final Properties props = new Properties();

    public LectorPropiedades(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo");
        }
        try (Reader reader = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            props.load(reader);
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo leer el archivo de propiedades", e);
        }
    }

    private void validarClave(String clave) {
        if (clave == null || clave.isBlank()) {
            throw new IllegalArgumentException("La clave no puede ser nula ni vacía");
        }
    }

    public String texto(String clave, String defecto) {
        validarClave(clave);
        return props.getProperty(clave, defecto);
    }

    public int entero(String clave, int defecto) {
        validarClave(clave);
        String val = props.getProperty(clave);
        if (val == null) {
            return defecto;
        }
        try {
            return Integer.parseInt(val.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valor entero inválido para " + clave + ": " + val, e);
        }
    }

    public boolean booleano(String clave, boolean defecto) {
        validarClave(clave);
        String val = props.getProperty(clave);
        if (val == null) {
            return defecto;
        }
        String norm = val.trim().toLowerCase(Locale.ROOT);
        if ("true".equals(norm)) return true;
        if ("false".equals(norm)) return false;
        throw new IllegalArgumentException("Valor booleano inválido para " + clave + ": " + val);
    }
}
