package ar.unrn;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ContadorLineas {
    public static int contarLineasNoVacias(Path archivo) throws IOException {
        if (archivo == null) {
            throw new IllegalArgumentException("Ruta nula");
        }
        int count = 0;
        try (BufferedReader br = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.isBlank()) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int contarPalabras(Path archivo) throws IOException {
        if (archivo == null) {
            throw new IllegalArgumentException("Ruta nula");
        }
        int total = 0;
        try (BufferedReader br = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String t = linea.trim();
                if (!t.isEmpty()) {
                    total += t.split("\\s+").length;
                }
            }
        }
        return total;
    }
}
