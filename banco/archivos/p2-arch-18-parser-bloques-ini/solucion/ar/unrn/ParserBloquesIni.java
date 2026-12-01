package ar.unrn;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class ParserBloquesIni {
    public Map<String, Map<String, String>> parsear(Path archivo) throws IOException, FormatoIniException {
        if (archivo == null) {
            throw new IllegalArgumentException("La ruta no puede ser nula");
        }
        if (!Files.isRegularFile(archivo)) {
            throw new NoSuchFileException(archivo.toString());
        }

        Map<String, Map<String, String>> resultado = new LinkedHashMap<>();
        String seccionActual = null;

        try (BufferedReader br = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            String raw;
            int nro = 0;
            while ((raw = br.readLine()) != null) {
                nro++;
                String linea = raw.trim();
                if (linea.isEmpty() || linea.startsWith("#") || linea.startsWith(";")) {
                    continue;
                }
                if (linea.startsWith("[") && linea.endsWith("]")) {
                    String nombre = linea.substring(1, linea.length() - 1).trim();
                    if (nombre.isEmpty()) {
                        throw new FormatoIniException("Sección vacía en línea " + nro);
                    }
                    seccionActual = nombre;
                    resultado.computeIfAbsent(seccionActual, k -> new LinkedHashMap<>());
                } else {
                    int eq = linea.indexOf('=');
                    if (eq <= 0) {
                        throw new FormatoIniException("Sintaxis inválida en línea " + nro);
                    }
                    if (seccionActual == null) {
                        throw new FormatoIniException("Clave fuera de sección en línea " + nro);
                    }
                    String clave = linea.substring(0, eq).trim();
                    String valor = linea.substring(eq + 1).trim();
                    resultado.get(seccionActual).put(clave, valor);
                }
            }
        }
        return resultado;
    }
}
