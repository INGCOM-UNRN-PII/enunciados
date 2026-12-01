package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RepositorioPaginadoTest {
    @TempDir Path tempDir;

    @Test
    @DisplayName("Pagina correctamente múltiples páginas e indica tieneSiguiente")
    void paginacionCompleta() throws IOException {
        var repo = new RepositorioEventosPaginado(tempDir.resolve("ev.log"));
        for (int i = 1; i <= 5; i++) repo.agregar("E" + i);

        var p0 = repo.leerPagina(0, 2);
        assertEquals(List.of("E1", "E2"), p0.elementos());
        assertTrue(p0.tieneSiguiente());

        var p2 = repo.leerPagina(2, 2);
        assertEquals(List.of("E5"), p2.elementos());
        assertFalse(p2.tieneSiguiente());
    }

    @Test
    @DisplayName("Archivo inexistente devuelve página vacía sin error")
    void archivoInexistente() throws IOException {
        var repo = new RepositorioEventosPaginado(tempDir.resolve("no.log"));
        var p = repo.leerPagina(0, 5);
        assertTrue(p.elementos().isEmpty());
        assertFalse(p.tieneSiguiente());
    }

    @Test
    @DisplayName("Página fuera de rango devuelve elementos vacíos")
    void paginaFueraRango() throws IOException {
        var repo = new RepositorioEventosPaginado(tempDir.resolve("ev.log"));
        repo.agregar("E1");
        var p = repo.leerPagina(3, 2);
        assertTrue(p.elementos().isEmpty());
        assertFalse(p.tieneSiguiente());
    }

    @Test
    @DisplayName("Rechaza parámetros de paginación inválidos")
    void parametrosInvalidos() {
        var repo = new RepositorioEventosPaginado(tempDir.resolve("ev.log"));
        assertThrows(IllegalArgumentException.class, () -> repo.leerPagina(-1, 2));
        assertThrows(IllegalArgumentException.class, () -> repo.leerPagina(0, 0));
    }
}
