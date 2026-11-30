package ar.unrn;

import java.time.LocalDate;
import java.util.Objects;

public class ServicioPrestamos {
    private final LectorCatalogo lector;
    private final EscritorCatalogo escritor;
    private final RepositorioPrestamos prestamos;
    private final PoliticaPrestamo politica;
    private final RelojBiblioteca reloj;

    public ServicioPrestamos(LectorCatalogo lector, EscritorCatalogo escritor,
                             RepositorioPrestamos prestamos, PoliticaPrestamo politica, RelojBiblioteca reloj) {
        this.lector = Objects.requireNonNull(lector);
        this.escritor = Objects.requireNonNull(escritor);
        this.prestamos = Objects.requireNonNull(prestamos);
        this.politica = Objects.requireNonNull(politica);
        this.reloj = Objects.requireNonNull(reloj);
    }

    public Prestamo prestar(String socio, String tipoSocio, String isbn) {
        if (socio == null || socio.isBlank() || isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("Socio e ISBN son obligatorios");
        }
        Libro libro = lector.buscarPorIsbn(isbn)
                .orElseThrow(() -> new IllegalStateException("Libro inexistente"));
        if (!libro.disponible()) {
            throw new IllegalStateException("Libro no disponible");
        }
        int dias = politica.diasPermitidos(tipoSocio);
        escritor.guardar(new Libro(libro.isbn(), libro.titulo(), false));
        LocalDate hoy = reloj.hoy();
        Prestamo p = new Prestamo(socio, isbn, hoy, hoy.plusDays(dias));
        prestamos.guardar(p);
        return p;
    }
}
