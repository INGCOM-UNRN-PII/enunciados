package ar.unrn;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class GestorPreferencias {
    private final Path archivo;
    private final Properties props = new Properties();

    public GestorPreferencias(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo");
        }
        this.archivo = archivo;
        recargar();
    }

    public void establecer(String clave, String valor) {
        if (clave == null || clave.isBlank() || valor == null) {
            throw new IllegalArgumentException("Clave y valor son obligatorios");
        }
        props.setProperty(clave, valor);
    }

    public String obtenerTexto(String clave, String valorDefecto) {
        return props.getProperty(clave, valorDefecto);
    }

    public int obtenerEntero(String clave, int valorDefecto) {
        String val = props.getProperty(clave);
        if (val == null) {
            return valorDefecto;
        }
        try {
            return Integer.parseInt(val.trim());
        } catch (NumberFormatException e) {
            throw new IllegalStateException("Valor no entero para clave: " + clave, e);
        }
    }

    public boolean obtenerBooleano(String clave, boolean valorDefecto) {
        String val = props.getProperty(clave);
        if (val == null) {
            return valorDefecto;
        }
        return Boolean.parseBoolean(val.trim());
    }

    public void guardar() {
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            try (Writer writer = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8)) {
                props.store(writer, "Preferencias de usuario");
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public void recargar() {
        props.clear();
        if (Files.exists(archivo)) {
            try (Reader reader = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
                props.load(reader);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
    }
}
