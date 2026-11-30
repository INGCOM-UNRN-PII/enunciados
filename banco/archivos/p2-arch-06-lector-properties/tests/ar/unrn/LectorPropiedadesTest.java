package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class LectorPropiedadesTest {
    @Test
    @DisplayName("Carga propiedades ignorando comentarios y líneas vacías")
    void cargaValida(@TempDir Path tempDir) throws IOException {
        Path f = tempDir.resolve("app.properties");
        Files.writeString(f, "# Comentario\n\nhost = localhost\nurl = jdbc:h2:mem:db=1\n", StandardCharsets.UTF_8);
        Map<String, String> props = LectorPropiedades.cargar(f);
        assertEquals(Map.of("host", "localhost", "url", "jdbc:h2:mem:db=1"), props);
    }

    @Test
    @DisplayName("Archivo solo con comentarios retorna mapa vacío")
    void soloComentarios(@TempDir Path tempDir) throws IOException {
        Path f = tempDir.resolve("vacio.properties");
        Files.writeString(f, "# nada\n   \n", StandardCharsets.UTF_8);
        assertTrue(LectorPropiedades.cargar(f).isEmpty());
    }

    @Test
    @DisplayName("Rechaza líneas sin '=' o sin clave")
    void lineaInvalida(@TempDir Path tempDir) throws IOException {
        Path f = tempDir.resolve("malo.properties");
        Files.writeString(f, "sin_igual\n", StandardCharsets.UTF_8);
        assertThrows(IllegalArgumentException.class, () -> LectorPropiedades.cargar(f));
    }

    @Test
    @DisplayName("Rechaza ruta nula")
    void rutaNula() {
        assertThrows(IllegalArgumentException.class, () -> LectorPropiedades.cargar(null));
    }
}
