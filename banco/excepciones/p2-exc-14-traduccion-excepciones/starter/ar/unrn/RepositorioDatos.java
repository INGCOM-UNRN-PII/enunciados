package ar.unrn;

import java.io.IOException;

@FunctionalInterface
public interface RepositorioDatos {
    String obtenerDato(String id) throws IOException;
}
