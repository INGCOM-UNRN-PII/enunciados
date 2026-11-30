package ar.unrn;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class ExploradorDirectorio {
    public static List<String> listarPorExtension(Path directorio, String extension) throws IOException {
        if (directorio == null || !Files.isDirectory(directorio)
                || extension == null || extension.isBlank()) {
            throw new IllegalArgumentException("Directorio o extensión inválida");
        }
        String ext = extension.trim().toLowerCase(Locale.ROOT);
        if (!ext.startsWith(".")) {
            ext = "." + ext;
        }
        List<String> nombres = new ArrayList<>();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(directorio)) {
            for (Path p : stream) {
                if (Files.isRegularFile(p)) {
                    String nombre = p.getFileName().toString();
                    if (nombre.toLowerCase(Locale.ROOT).endsWith(ext)) {
                        nombres.add(nombre);
                    }
                }
            }
        }
        Collections.sort(nombres);
        return nombres;
    }

    public static long tamanoTotalBytes(Path directorio) throws IOException {
        if (directorio == null || !Files.isDirectory(directorio)) {
            throw new IllegalArgumentException("Directorio inválido");
        }
        long total = 0;
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(directorio)) {
            for (Path p : stream) {
                if (Files.isRegularFile(p)) {
                    total += Files.size(p);
                }
            }
        }
        return total;
    }
}
