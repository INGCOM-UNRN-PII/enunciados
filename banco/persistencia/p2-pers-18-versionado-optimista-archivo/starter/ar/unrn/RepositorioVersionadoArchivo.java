package ar.unrn;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;

public class RepositorioVersionadoArchivo {
    public RepositorioVersionadoArchivo(Path archivo) throws IOException {
        throw new UnsupportedOperationException("Completar");
    }
    public DocumentoVersionado crear(String id, String contenido) throws IOException { throw new UnsupportedOperationException("Completar"); }
    public Optional<DocumentoVersionado> leer(String id) { throw new UnsupportedOperationException("Completar"); }
    public DocumentoVersionado actualizar(String id, String nuevoContenido, int versionEsperada) throws IOException { throw new UnsupportedOperationException("Completar"); }
}
