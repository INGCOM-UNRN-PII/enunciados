package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class LimpiadorTemporalesTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Elimina recursivamente archivos con las extensiones indicadas y conserva el resto")
    void limpiaRecursivamente() throws IOException {
        Path keep = Files.write(tempDir.resolve("datos.txt"), new byte[10]);
        Path t1 = Files.write(tempDir.resolve("a.tmp"), new byte[15]);
        Path sub = Files.createDirectory(tempDir.resolve("sub"));
        Path t2 = Files.write(sub.resolve("b.BAK"), new byte[25]);

        ResumenLimpieza res = new LimpiadorTemporales().limpiar(tempDir, Set.of(".tmp", "bak"));
        assertEquals(2, res.archivosEliminados());
        assertEquals(40L, res.bytesLiberados());
        assertTrue(Files.exists(keep));
        assertFalse(Files.exists(t1));
        assertFalse(Files.exists(t2));
    }

    @Test
    @DisplayName("Devuelve 0 eliminados si no hay coincidencias")
    void sinCoincidencias() throws IOException {
        Files.write(tempDir.resolve("doc.md"), new byte[5]);
        ResumenLimpieza res = new LimpiadorTemporales().limpiar(tempDir, Set.of("tmp"));
        assertEquals(0, res.archivosEliminados());
        assertEquals(0L, res.bytesLiberados());
    }

    @Test
    @DisplayName("Lanza NoSuchFileException si el directorio no existe")
    void directorioInexistente() {
        assertThrows(NoSuchFileException.class,
                () -> new LimpiadorTemporales().limpiar(tempDir.resolve("nope"), Set.of("tmp")));
    }

    @Test
    @DisplayName("Valida parámetros nulos o extensiones vacías")
    void precondiciones() {
        assertThrows(IllegalArgumentException.class,
                () -> new LimpiadorTemporales().limpiar(tempDir, Set.of()));
        assertThrows(IllegalArgumentException.class,
                () -> new LimpiadorTemporales().limpiar(null, Set.of("tmp")));
    }
}
