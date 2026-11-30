package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class CachePersistenteTest {

    @Test
    @DisplayName("Recupera estado desde WAL sin haber compactado snapshot")
    void recuperaDesdeWal(@TempDir Path tempDir) {
        Path snap = tempDir.resolve("snap.dat");
        Path wal = tempDir.resolve("ops.wal");

        CachePersistente c1 = new CachePersistente(snap, wal);
        c1.poner("a", "1");
        c1.poner("b", "2");
        c1.eliminar("a");

        CachePersistente c2 = new CachePersistente(snap, wal);
        assertEquals(1, c2.tamanio());
        assertEquals(Optional.empty(), c2.obtener("a"));
        assertEquals(Optional.of("2"), c2.obtener("b"));
    }

    @Test
    @DisplayName("Compactar snapshot consolida estado y elimina el WAL")
    void compactarSnapshot(@TempDir Path tempDir) {
        Path snap = tempDir.resolve("snap.dat");
        Path wal = tempDir.resolve("ops.wal");

        CachePersistente c1 = new CachePersistente(snap, wal);
        c1.poner("x", "10");
        c1.poner("y", "20");
        c1.compactarSnapshot();

        assertTrue(Files.exists(snap));
        assertFalse(Files.exists(wal));

        c1.poner("z", "30");
        CachePersistente c2 = new CachePersistente(snap, wal);
        assertEquals(3, c2.tamanio());
        assertEquals(Optional.of("10"), c2.obtener("x"));
        assertEquals(Optional.of("30"), c2.obtener("z"));
    }

    @Test
    @DisplayName("Eliminar clave inexistente retorna false")
    void eliminarInexistente(@TempDir Path tempDir) {
        CachePersistente c = new CachePersistente(tempDir.resolve("s"), tempDir.resolve("w"));
        assertFalse(c.eliminar("no"));
    }

    @Test
    @DisplayName("Valida rutas y claves/valores inválidos")
    void validaciones(@TempDir Path tempDir) {
        assertThrows(IllegalArgumentException.class, () -> new CachePersistente(null, tempDir.resolve("w")));
        CachePersistente c = new CachePersistente(tempDir.resolve("s"), tempDir.resolve("w"));
        assertThrows(IllegalArgumentException.class, () -> c.poner("", "1"));
        assertThrows(IllegalArgumentException.class, () -> c.poner("k\t1", "1"));
    }
}
