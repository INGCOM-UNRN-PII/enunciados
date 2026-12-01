package ar.unrn;

import java.io.IOException;

public interface CanalDatos extends AutoCloseable {
    String leer() throws IOException;

    @Override
    void close() throws IOException;
}
