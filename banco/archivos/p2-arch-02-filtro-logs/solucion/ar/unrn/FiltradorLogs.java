package ar.unrn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class FiltradorLogs {
    public static int filtrarPorNivel(Path origen, Path destino, String nivel) throws IOException {
        if (origen == null || destino == null || nivel == null || nivel.isBlank()) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        String prefijo = "[" + nivel.trim().toUpperCase(Locale.ROOT) + "]";
        int escritas = 0;
        try (BufferedReader br = Files.newBufferedReader(origen, StandardCharsets.UTF_8);
             BufferedWriter bw = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.toUpperCase(Locale.ROOT).startsWith(prefijo)) {
                    bw.write(linea);
                    bw.newLine();
                    escritas++;
                }
            }
        }
        return escritas;
    }
}
