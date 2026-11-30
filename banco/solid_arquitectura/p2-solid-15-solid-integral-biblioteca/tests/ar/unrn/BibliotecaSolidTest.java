package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class BibliotecaSolidTest {
    @Test
    @DisplayName("Presta libro a docente por 14 días y lo marca no disponible")
    void prestaADocente() {
        RepositorioBibliotecaMemoria repo = new RepositorioBibliotecaMemoria();
        repo.guardar(new Libro("978-1", "Clean Code", true));
        ServicioPrestamos srv = new ServicioPrestamos(
                repo, repo, repo, new PoliticaEstandar(), () -> LocalDate.of(2026, 4, 1));

        Prestamo p = srv.prestar("Juan", "DOCENTE", "978-1");
        assertEquals(LocalDate.of(2026, 4, 15), p.fechaDevolucionEsperada());
        assertFalse(repo.buscarPorIsbn("978-1").orElseThrow().disponible());
    }

    @Test
    @DisplayName("Presta libro a estudiante por 7 días")
    void prestaAEstudiante() {
        RepositorioBibliotecaMemoria repo = new RepositorioBibliotecaMemoria();
        repo.guardar(new Libro("978-2", "Refactoring", true));
        ServicioPrestamos srv = new ServicioPrestamos(
                repo, repo, repo, new PoliticaEstandar(), () -> LocalDate.of(2026, 4, 1));

        Prestamo p = srv.prestar("Maria", "ESTUDIANTE", "978-2");
        assertEquals(LocalDate.of(2026, 4, 8), p.fechaDevolucionEsperada());
        assertEquals(1, repo.listarPorSocio("Maria").size());
    }

    @Test
    @DisplayName("Rechaza préstamo de libro ya prestado o inexistente")
    void rechazaNoDisponible() {
        RepositorioBibliotecaMemoria repo = new RepositorioBibliotecaMemoria();
        repo.guardar(new Libro("978-1", "Clean Code", false));
        ServicioPrestamos srv = new ServicioPrestamos(
                repo, repo, repo, new PoliticaEstandar(), () -> LocalDate.of(2026, 4, 1));

        assertThrows(IllegalStateException.class, () -> srv.prestar("Juan", "DOCENTE", "978-1"));
        assertThrows(IllegalStateException.class, () -> srv.prestar("Juan", "DOCENTE", "NO-EXISTE"));
    }

    @Test
    @DisplayName("Política extensible con nueva categoría sin tocar ServicioPrestamos")
    void politicaExtensible() {
        RepositorioBibliotecaMemoria repo = new RepositorioBibliotecaMemoria();
        repo.guardar(new Libro("978-3", "DDD", true));
        PoliticaPrestamo investigador = tipo -> 30;
        ServicioPrestamos srv = new ServicioPrestamos(
                repo, repo, repo, investigador, () -> LocalDate.of(2026, 4, 1));
        Prestamo p = srv.prestar("Lucia", "INVESTIGADOR", "978-3");
        assertEquals(LocalDate.of(2026, 5, 1), p.fechaDevolucionEsperada());
    }
}
