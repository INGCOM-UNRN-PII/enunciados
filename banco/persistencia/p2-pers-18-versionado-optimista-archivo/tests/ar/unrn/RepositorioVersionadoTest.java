package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class RepositorioVersionadoTest {
    @TempDir Path tempDir;

    @Test
    @DisplayName("Crea, actualiza con versión correcta y persiste en disco")
    void creaYActualiza() throws IOException {
        Path f = tempDir.resolve("docs.dat");
        var repo = new RepositorioVersionadoArchivo(f);
        var v1 = repo.crear("d1", "inicial");
        assertEquals(1, v1.version());
        var v2 = repo.actualizar("d1", "editado", 1);
        assertEquals(2, v2.version());

        var repo2 = new RepositorioVersionadoArchivo(f);
        assertEquals(v2, repo2.leer("d1").orElseThrow());
    }

    @Test
    @DisplayName("Lanza ConflictoVersionException si la versión esperada es obsoleta")
    void conflictoDeVersion() throws IOException {
        var repo = new RepositorioVersionadoArchivo(tempDir.resolve("docs.dat"));
        repo.crear("d1", "v1");
        repo.actualizar("d1", "v2", 1);
        assertThrows(ConflictoVersionException.class, () -> repo.actualizar("d1", "v3", 1));
    }

    @Test
    @DisplayName("Imposibilita crear documento con ID duplicado")
    void idDuplicado() throws IOException {
        var repo = new RepositorioVersionadoArchivo(tempDir.resolve("docs.dat"));
        repo.crear("d1", "a");
        assertThrows(IllegalStateException.class, () -> repo.crear("d1", "b"));
    }

    @Test
    @DisplayName("Actualizar documento inexistente lanza IllegalArgumentException")
    void actualizarInexistente() throws IOException {
        var repo = new RepositorioVersionadoArchivo(tempDir.resolve("docs.dat"));
        assertThrows(IllegalArgumentException.class, () -> repo.actualizar("no", "x", 1));
    }
}
