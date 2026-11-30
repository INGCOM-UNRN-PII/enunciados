package ar.unrn;

import java.nio.file.Path;
import java.util.Optional;

public class CachePersistente {
    public CachePersistente(Path snapshot, Path wal) {
        throw new UnsupportedOperationException("Completar");
    }

    public void poner(String clave, String valor) {
        throw new UnsupportedOperationException("Completar");
    }

    public boolean eliminar(String clave) {
        throw new UnsupportedOperationException("Completar");
    }

    public Optional<String> obtener(String clave) {
        throw new UnsupportedOperationException("Completar");
    }

    public int tamanio() {
        throw new UnsupportedOperationException("Completar");
    }

    public void compactarSnapshot() {
        throw new UnsupportedOperationException("Completar");
    }
}
