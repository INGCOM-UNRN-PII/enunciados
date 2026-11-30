package ar.unrn;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class EscritorSeguro {
    public void escribirAtomico(Path destino, String contenido) {
        if (destino == null || contenido == null) {
            throw new IllegalArgumentException("Destino y contenido son obligatorios");
        }
        try {
            Path dir = destino.getParent();
            if (dir != null) {
                Files.createDirectories(dir);
            } else {
                dir = Path.of(".");
            }
            if (Files.exists(destino)) {
                Path bak = rutaBackup(destino);
                Files.copy(destino, bak, StandardCopyOption.REPLACE_EXISTING);
            }
            Path tmp = Files.createTempFile(dir, destino.getFileName().toString(), ".tmp");
            try {
                Files.writeString(tmp, contenido, StandardCharsets.UTF_8);
                try {
                    Files.move(tmp, destino, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                } catch (AtomicMoveNotSupportedException ex) {
                    Files.move(tmp, destino, StandardCopyOption.REPLACE_EXISTING);
                }
            } finally {
                Files.deleteIfExists(tmp);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public boolean restaurarBackup(Path destino) {
        if (destino == null) {
            throw new IllegalArgumentException("El destino no puede ser nulo");
        }
        Path bak = rutaBackup(destino);
        if (Files.notExists(bak)) {
            return false;
        }
        try {
            Files.copy(bak, destino, StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Path rutaBackup(Path destino) {
        return destino.resolveSibling(destino.getFileName().toString() + ".bak");
    }
}
