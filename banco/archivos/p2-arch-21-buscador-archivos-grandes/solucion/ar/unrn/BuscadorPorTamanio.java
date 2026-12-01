package ar.unrn;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class BuscadorPorTamanio {
    public List<ArchivoTamano> buscar(Path raiz, long minBytes) throws IOException {
        if (raiz == null || minBytes < 0) {
            throw new IllegalArgumentException("Raíz nula o minBytes negativo");
        }
        if (!Files.isDirectory(raiz)) {
            throw new NoSuchFileException(raiz.toString());
        }
        try (Stream<Path> walk = Files.walk(raiz)) {
            return walk.filter(Files::isRegularFile)
                    .map(p -> {
                        try {
                            return new ArchivoTamano(raiz.relativize(p), Files.size(p));
                        } catch (IOException e) {
                            throw new UncheckedIOException(e);
                        }
                    })
                    .filter(a -> a.bytes() >= minBytes)
                    .sorted(Comparator.comparingLong(ArchivoTamano::bytes).reversed()
                            .thenComparing(a -> a.rutaRelativa().toString()))
                    .toList();
        } catch (UncheckedIOException e) {
            throw e.getCause();
        }
    }
}
