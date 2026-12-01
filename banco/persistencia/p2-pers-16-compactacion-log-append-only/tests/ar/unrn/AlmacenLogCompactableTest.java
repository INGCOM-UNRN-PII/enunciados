package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class AlmacenLogCompactableTest {
    @TempDir Path tempDir;

    @Test
    @DisplayName("Compacta sobrescrituras y eliminaciones preservando el estado")
    void compactaLog() throws IOException {
        Path log = tempDir.resolve("wal.log");
        var db = new AlmacenLogCompactable(log);
        db.put("k1", "v1");
        db.put("k1", "v2");
        db.put("k2", "x");
        db.delete("k2");

        int ahorradas = db.compactar();
        assertEquals(3, ahorradas);
        assertEquals(1, Files.readAllLines(log).size());

        var recargada = new AlmacenLogCompactable(log);
        assertEquals(Optional.of("v2"), recargada.get("k1"));
        assertTrue(recargada.get("k2").isEmpty());
    }

    @Test
    @DisplayName("Rechaza claves con separador pipe")
    void rechazaPipe() throws IOException {
        var db = new AlmacenLogCompactable(tempDir.resolve("wal.log"));
        assertThrows(IllegalArgumentException.class, () -> db.put("a|b", "1"));
    }

    @Test
    @DisplayName("Compactar log vacío devuelve 0")
    void compactarVacio() throws IOException {
        var db = new AlmacenLogCompactable(tempDir.resolve("vacio.log"));
        assertEquals(0, db.compactar());
    }

    @Test
    @DisplayName("Reconstruye estado al abrir archivo existente sin compactar")
    void reconstruyeSinCompactar() throws IOException {
        Path log = tempDir.resolve("db.log");
        var db1 = new AlmacenLogCompactable(log);
        db1.put("u", "ana");
        db1.put("u", "luis");
        var db2 = new AlmacenLogCompactable(log);
        assertEquals(Optional.of("luis"), db2.get("u"));
    }
}
