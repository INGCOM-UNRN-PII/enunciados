package ar.unrn;
import java.util.Optional;
public interface LectorCatalogo {
    Optional<Libro> buscarPorIsbn(String isbn);
}
