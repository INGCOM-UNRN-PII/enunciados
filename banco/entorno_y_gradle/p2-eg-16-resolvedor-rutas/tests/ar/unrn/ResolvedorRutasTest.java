package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ResolvedorRutasTest {
    @Test
    @DisplayName("Resuelve rutas válidas dentro del directorio base")
    void resuelveDentroDeBase(@TempDir Path tempDir) {
        Path res = ResolvedorRutas.resolverRecurso(tempDir, "config/../datos/app.json");
        assertEquals(tempDir.toAbsolutePath().normalize().resolve("datos/app.json"), res);
    }

    @Test
    @DisplayName("Bloquea path traversal y rutas absolutas")
    void bloqueaEscape(@TempDir Path tempDir) {
        assertThrows(IllegalArgumentException.class,
            () -> ResolvedorRutas.resolverRecurso(tempDir, "../../etc/passwd"));
        assertThrows(IllegalArgumentException.class,
            () -> ResolvedorRutas.resolverRecurso(tempDir, tempDir.resolve("a.txt").toString()));
    }

    @Test
    @DisplayName("Extrae extensiones en minúsculas correctamente")
    void extraeExtension() {
        assertEquals("json", ResolvedorRutas.extension(Path.of("a/b/Config.JSON")));
        assertEquals("", ResolvedorRutas.extension(Path.of("README")));
        assertEquals("", ResolvedorRutas.extension(Path.of(".gitignore")));
        assertEquals("", ResolvedorRutas.extension(Path.of("archivo.")));
    }

    @Test
    @DisplayName("Rechaza argumentos nulos o en blanco")
    void rechazaNulos() {
        assertThrows(IllegalArgumentException.class, () -> ResolvedorRutas.resolverRecurso(null, "a.txt"));
        assertThrows(IllegalArgumentException.class, () -> ResolvedorRutas.resolverRecurso(Path.of("."), "  "));
        assertThrows(IllegalArgumentException.class, () -> ResolvedorRutas.extension(null));
    }
}
