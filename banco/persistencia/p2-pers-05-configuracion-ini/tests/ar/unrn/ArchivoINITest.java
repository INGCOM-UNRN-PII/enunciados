package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class ArchivoINITest {

    @Test
    @DisplayName("Carga archivo INI ignorando comentarios y líneas en blanco")
    void cargarIniConComentarios(@TempDir Path tempDir) throws IOException {
        Path ini = tempDir.resolve("config.ini");
        Files.writeString(ini,
                "# Comentario inicial\n"
                + "[database]\n"
                + "host = localhost\n"
                + "port = 5432\n\n"
                + "; Otro comentario\n"
                + "[app]\n"
                + "debug = true\n");

        ArchivoINI cfg = new ArchivoINI();
        cfg.cargar(ini);

        assertEquals(Optional.of("localhost"), cfg.obtener("database", "host"));
        assertEquals(Optional.of("5432"), cfg.obtener("database", "port"));
        assertEquals(Optional.of("true"), cfg.obtener("app", "debug"));
        assertEquals(Set.of("host", "port"), cfg.clavesDeSeccion("database"));
    }

    @Test
    @DisplayName("Modifica valores, guarda y recarga desde disco")
    void guardarYRecargar(@TempDir Path tempDir) {
        Path ini = tempDir.resolve("salida.ini");
        ArchivoINI cfg = new ArchivoINI();
        cfg.establecer("server", "puerto", "8080");
        cfg.establecer("server", "modo", "prod");
        cfg.guardar(ini);

        ArchivoINI otro = new ArchivoINI();
        otro.cargar(ini);
        assertEquals(Optional.of("8080"), otro.obtener("server", "puerto"));
        assertEquals(Optional.empty(), otro.obtener("inexistente", "k"));
    }

    @Test
    @DisplayName("Lanza excepción si hay clave fuera de sección o línea sin '='")
    void formatoInvalido(@TempDir Path tempDir) throws IOException {
        Path mal1 = tempDir.resolve("mal1.ini");
        Files.writeString(mal1, "clave=valor\n");
        ArchivoINI cfg = new ArchivoINI();
        assertThrows(IllegalArgumentException.class, () -> cfg.cargar(mal1));

        Path mal2 = tempDir.resolve("mal2.ini");
        Files.writeString(mal2, "[sec]\nsin_igual\n");
        assertThrows(IllegalArgumentException.class, () -> cfg.cargar(mal2));
    }

    @Test
    @DisplayName("Lanza excepción si el archivo no existe")
    void archivoInexistente(@TempDir Path tempDir) {
        ArchivoINI cfg = new ArchivoINI();
        assertThrows(IllegalArgumentException.class, () -> cfg.cargar(tempDir.resolve("no.ini")));
    }
}
