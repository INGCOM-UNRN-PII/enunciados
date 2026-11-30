package ar.unrn;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class CopiadorSeguro {
    public static void copiarSinSobrescribir(Path origen, Path destino) throws IOException {
        if (origen == null || destino == null) {
            throw new IllegalArgumentException("Rutas nulas");
        }
        if (!Files.exists(origen) || !Files.isRegularFile(origen)) {
            throw new NoSuchFileException(origen.toString());
        }
        if (Files.exists(destino)) {
            throw new FileAlreadyExistsException(destino.toString());
        }
        Path padre = destino.getParent();
        if (padre != null) {
            Files.createDirectories(padre);
        }
        Files.copy(origen, destino);
    }
}
