package ar.unrn;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class SincronizadorDirectorio {
    public static int copiarNuevos(Path origenDir, Path destinoDir) throws IOException {
        if (origenDir == null || destinoDir == null || !Files.isDirectory(origenDir)) {
            throw new IllegalArgumentException("Directorio de origen inválido");
        }
        if (Files.exists(destinoDir) && !Files.isDirectory(destinoDir)) {
            throw new IllegalArgumentException("El destino existe y no es un directorio");
        }
        Files.createDirectories(destinoDir);
        int copiados = 0;
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(origenDir)) {
            for (Path p : stream) {
                if (Files.isRegularFile(p)) {
                    Path target = destinoDir.resolve(p.getFileName());
                    if (!Files.exists(target)) {
                        Files.copy(p, target);
                        copiados++;
                    }
                }
            }
        }
        return copiados;
    }
}
