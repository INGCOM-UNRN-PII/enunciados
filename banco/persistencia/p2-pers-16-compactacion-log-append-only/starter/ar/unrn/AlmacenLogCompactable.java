package ar.unrn;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;

public class AlmacenLogCompactable {
    public AlmacenLogCompactable(Path archivoLog) throws IOException {
        throw new UnsupportedOperationException("Completar");
    }
    public void put(String clave, String valor) throws IOException { throw new UnsupportedOperationException("Completar"); }
    public void delete(String clave) throws IOException { throw new UnsupportedOperationException("Completar"); }
    public Optional<String> get(String clave) { throw new UnsupportedOperationException("Completar"); }
    public int compactar() throws IOException { throw new UnsupportedOperationException("Completar"); }
}
