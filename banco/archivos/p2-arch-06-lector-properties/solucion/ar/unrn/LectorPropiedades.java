package ar.unrn;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class LectorPropiedades {
    public static Map<String, String> cargar(Path archivo) throws IOException {
        if (archivo == null) {
            throw new IllegalArgumentException("Ruta nula");
        }
        Map<String, String> mapa = new LinkedHashMap<>();
        try (BufferedReader br = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String t = linea.trim();
                if (t.isEmpty() || t.startsWith("#")) {
                    continue;
                }
                int eq = t.indexOf('=');
                if (eq <= 0) {
                    throw new IllegalArgumentException("Línea inválida: " + linea);
                }
                String clave = t.substring(0, eq).trim();
                String valor = t.substring(eq + 1).trim();
                mapa.put(clave, valor);
            }
        }
        return mapa;
    }
}
