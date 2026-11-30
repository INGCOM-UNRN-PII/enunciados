package ar.unrn;
import java.util.*;
public class RepositorioBibliotecaMemoria implements LectorCatalogo, EscritorCatalogo, RepositorioPrestamos {
    @Override public Optional<Libro> buscarPorIsbn(String isbn) { throw new UnsupportedOperationException("Completar"); }
    @Override public void guardar(Libro libro) { throw new UnsupportedOperationException("Completar"); }
    @Override public void guardar(Prestamo prestamo) { throw new UnsupportedOperationException("Completar"); }
    @Override public List<Prestamo> listarPorSocio(String socio) { throw new UnsupportedOperationException("Completar"); }
}
