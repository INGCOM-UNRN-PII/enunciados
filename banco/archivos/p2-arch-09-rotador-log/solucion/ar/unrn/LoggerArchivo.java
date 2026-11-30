package ar.unrn;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class LoggerArchivo {
    public static void registrar(Path archivo, String mensaje) throws IOException {
        if (archivo == null || mensaje == null) {
            throw new IllegalArgumentException("Archivo o mensaje nulo");
        }
        try (BufferedWriter bw = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            bw.write(mensaje);
            bw.newLine();
        }
    }

    public static List<String> leerUltimas(Path archivo, int n) throws IOException {
        if (archivo == null || n < 0) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        if (n == 0 || !Files.exists(archivo)) {
            return List.of();
        }
        List<String> todas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
        int desde = Math.max(0, todas.size() - n);
        return todas.subList(desde, todas.size());
    }
}
