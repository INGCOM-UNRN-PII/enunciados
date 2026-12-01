package ar.unrn;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Stream;

public class LimpiadorTemporales {
    public ResumenLimpieza limpiar(Path raiz, Set<String> extensiones) throws IOException {
        if (raiz == null || extensiones == null || extensiones.isEmpty()) {
            throw new IllegalArgumentException("Raíz y extensiones son obligatorias");
        }
        if (!Files.isDirectory(raiz)) {
            throw new NoSuchFileException(raiz.toString());
        }
        Set<String> extsNorm = new HashSet<>();
        for (String ext : extensiones) {
            if (ext != null && !ext.isBlank()) {
                String e = ext.trim().toLowerCase(Locale.ROOT);
                if (e.startsWith(".")) {
                    e = e.substring(1);
                }
                extsNorm.add(e);
            }
        }
        if (extsNorm.isEmpty()) {
            throw new IllegalArgumentException("Debe indicar al menos una extensión válida");
        }

        List<Path> candidatos;
        try (Stream<Path> walk = Files.walk(raiz)) {
            candidatos = walk.filter(Files::isRegularFile)
                    .filter(p -> extsNorm.contains(extraerExtension(p.getFileName().toString())))
                    .toList();
        }

        int eliminados = 0;
        long bytes = 0;
        for (Path p : candidatos) {
            long size = Files.size(p);
            if (Files.deleteIfExists(p)) {
                eliminados++;
                bytes += size;
            }
        }
        return new ResumenLimpieza(eliminados, bytes);
    }

    private String extraerExtension(String nombre) {
        int idx = nombre.lastIndexOf('.');
        if (idx <= 0 || idx == nombre.length() - 1) {
            return "";
        }
        return nombre.substring(idx + 1).toLowerCase(Locale.ROOT);
    }
}
