package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class RepositorioTareasArchivoTest {

    @Test
    @DisplayName("Crea, completa y elimina tareas persistiendo en archivo")
    void crudCompleto(@TempDir Path tempDir) {
        Path db = tempDir.resolve("tareas.db");
        RepositorioTareasArchivo repo = new RepositorioTareasArchivo(db);
        Tarea t1 = repo.crear("Estudiar Java");
        Tarea t2 = repo.crear("Hacer TP");

        assertTrue(repo.marcarCompletada(t1.id()));
        assertTrue(repo.eliminar(t2.id()));
        assertFalse(repo.eliminar(999));

        RepositorioTareasArchivo reabierto = new RepositorioTareasArchivo(db);
        assertEquals(1, reabierto.listar().size());
        assertEquals(Optional.of(new Tarea(1, "Estudiar Java", true)), reabierto.buscarPorId(1));

        Tarea t3 = reabierto.crear("Rendir final");
        assertEquals(3, t3.id());
    }

    @Test
    @DisplayName("Repositorio nuevo sobre archivo inexistente inicia vacío")
    void iniciaVacio(@TempDir Path tempDir) {
        RepositorioTareasArchivo repo = new RepositorioTareasArchivo(tempDir.resolve("nuevo.db"));
        assertTrue(repo.listar().isEmpty());
        assertEquals(Optional.empty(), repo.buscarPorId(1));
    }

    @Test
    @DisplayName("Marcar completada tarea inexistente devuelve false")
    void marcarInexistente(@TempDir Path tempDir) {
        RepositorioTareasArchivo repo = new RepositorioTareasArchivo(tempDir.resolve("t.db"));
        assertFalse(repo.marcarCompletada(42));
    }

    @Test
    @DisplayName("Rechaza descripción vacía o nula")
    void validaDescripcion(@TempDir Path tempDir) {
        RepositorioTareasArchivo repo = new RepositorioTareasArchivo(tempDir.resolve("t.db"));
        assertThrows(IllegalArgumentException.class, () -> repo.crear("  "));
        assertThrows(IllegalArgumentException.class, () -> repo.crear(null));
    }
}
