package ar.unrn;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;

public class LogRotativo {
    private final Path archivoBase;
    private final long maxBytes;
    private final int maxBackups;

    public LogRotativo(Path archivoBase, long maxBytes, int maxBackups) {
        if (archivoBase == null || maxBytes <= 0 || maxBackups < 1) {
            throw new IllegalArgumentException("Parámetros inválidos para LogRotativo");
        }
        this.archivoBase = archivoBase;
        this.maxBytes = maxBytes;
        this.maxBackups = maxBackups;
    }

    public void escribir(String linea) {
        if (linea == null || linea.isBlank()) {
            throw new IllegalArgumentException("La línea no puede estar vacía");
        }
        String conSalto = linea + System.lineSeparator();
        byte[] bytes = conSalto.getBytes(StandardCharsets.UTF_8);
        try {
            if (archivoBase.getParent() != null) {
                Files.createDirectories(archivoBase.getParent());
            }
            if (Files.exists(archivoBase) && Files.size(archivoBase) + bytes.length > maxBytes) {
                rotar();
            }
            Files.write(archivoBase, bytes, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private void rotar() throws IOException {
        Path ultimo = backup(maxBackups);
        Files.deleteIfExists(ultimo);
        for (int i = maxBackups - 1; i >= 1; i--) {
            Path src = backup(i);
            if (Files.exists(src)) {
                Files.move(src, backup(i + 1), StandardCopyOption.REPLACE_EXISTING);
            }
        }
        if (Files.exists(archivoBase)) {
            Files.move(archivoBase, backup(1), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private Path backup(int n) {
        return archivoBase.resolveSibling(archivoBase.getFileName().toString() + "." + n);
    }
}
