package ar.unrn;

import java.util.*;

public class RepositorioBibliotecaMemoria implements LectorCatalogo, EscritorCatalogo, RepositorioPrestamos {
    private final Map<String, Libro> libros = new HashMap<>();
    private final List<Prestamo> prestamos = new ArrayList<>();

    @Override public Optional<Libro> buscarPorIsbn(String isbn) { return Optional.ofNullable(libros.get(isbn)); }
    @Override public void guardar(Libro libro) { libros.put(libro.isbn(), libro); }
    @Override public void guardar(Prestamo prestamo) { prestamos.add(prestamo); }
    @Override public List<Prestamo> listarPorSocio(String socio) {
        return prestamos.stream().filter(p -> p.socio().equals(socio)).toList();
    }
}
