package ar.unrn;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class ArchivoINI {
    private final Map<String, Map<String, String>> secciones = new LinkedHashMap<>();

    public void cargar(Path archivo) {
        if (archivo == null || Files.notExists(archivo)) {
            throw new IllegalArgumentException("El archivo INI no existe");
        }
        secciones.clear();
        try {
            List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
            String seccionActual = null;
            for (String raw : lineas) {
                String linea = raw.trim();
                if (linea.isEmpty() || linea.startsWith("#") || linea.startsWith(";")) {
                    continue;
                }
                if (linea.startsWith("[") && linea.endsWith("]")) {
                    seccionActual = linea.substring(1, linea.length() - 1).trim();
                    if (seccionActual.isEmpty()) {
                        throw new IllegalArgumentException("Sección vacía");
                    }
                    secciones.putIfAbsent(seccionActual, new LinkedHashMap<>());
                } else {
                    if (seccionActual == null) {
                        throw new IllegalArgumentException("Clave fuera de sección: " + linea);
                    }
                    int eq = linea.indexOf('=');
                    if (eq <= 0) {
                        throw new IllegalArgumentException("Línea inválida en INI: " + linea);
                    }
                    String clave = linea.substring(0, eq).trim();
                    String valor = linea.substring(eq + 1).trim();
                    secciones.get(seccionActual).put(clave, valor);
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public void guardar(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("Archivo nulo");
        }
        List<String> salida = new ArrayList<>();
        for (Map.Entry<String, Map<String, String>> sec : secciones.entrySet()) {
            salida.add("[" + sec.getKey() + "]");
            for (Map.Entry<String, String> kv : sec.getValue().entrySet()) {
                salida.add(kv.getKey() + "=" + kv.getValue());
            }
        }
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            Files.write(archivo, salida, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public void establecer(String seccion, String clave, String valor) {
        if (seccion == null || seccion.isBlank() || clave == null || clave.isBlank() || valor == null) {
            throw new IllegalArgumentException("Sección, clave y valor son obligatorios");
        }
        secciones.computeIfAbsent(seccion.trim(), k -> new LinkedHashMap<>()).put(clave.trim(), valor);
    }

    public Optional<String> obtener(String seccion, String clave) {
        Map<String, String> sec = secciones.get(seccion);
        if (sec == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(sec.get(clave));
    }

    public Set<String> clavesDeSeccion(String seccion) {
        Map<String, String> sec = secciones.get(seccion);
        if (sec == null) {
            return Set.of();
        }
        return Collections.unmodifiableSet(sec.keySet());
    }
}
