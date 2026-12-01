package ar.unrn;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;

public class AnalizadorExtensiones {
    public Map<String, Long> contarPorExtension(Path raiz) throws IOException {
        if (raiz == null) {
            throw new IllegalArgumentException("La raíz no puede ser nula");
        }
        if (!Files.isDirectory(raiz)) {
            throw new NoSuchFileException(raiz.toString());
        }
        Map<String, Long> conteo = new HashMap<>();
        try (Stream<Path> walk = Files.walk(raiz)) {
            walk.filter(Files::isRegularFile).forEach(p -> {
                String ext = extraerExtension(p.getFileName().toString());
                conteo.merge(ext, 1L, Long::sum);
            });
        }
        return conteo;
    }

    private String extraerExtension(String nombre) {
        int idx = nombre.lastIndexOf('.');
        if (idx <= 0 || idx == nombre.length() - 1) {
            return "sin_extension";
        }
        return nombre.substring(idx + 1).toLowerCase(Locale.ROOT);
    }
}
