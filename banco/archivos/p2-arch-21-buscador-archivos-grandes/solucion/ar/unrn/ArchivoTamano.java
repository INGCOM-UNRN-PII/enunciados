package ar.unrn;

import java.nio.file.Path;

public class ArchivoTamano {
    private final Path rutaRelativa;
    private final long bytes;

    public ArchivoTamano(Path rutaRelativa, long bytes) {
        this.rutaRelativa = rutaRelativa;
        this.bytes = bytes;
    }

    public Path rutaRelativa() {
        return rutaRelativa;
    }

    public long bytes() {
        return bytes;
    }
}
