package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CatalogoBinarioTest {

    @Test
    @DisplayName("Guarda y carga una lista de productos preservando todos sus datos")
    void guardarYCargar(@TempDir Path tempDir) {
        CatalogoBinario repo = new CatalogoBinario();
        Path archivo = tempDir.resolve("datos/catalogo.bin");
        List<Producto> entrada = List.of(
                new Producto("P01", "Teclado", 25000.0),
                new Producto("P02", "Mouse", 12000.5)
        );

        repo.guardar(archivo, entrada);
        List<Producto> leidos = repo.cargar(archivo);
        assertEquals(entrada, leidos);
    }

    @Test
    @DisplayName("Cargar archivo inexistente devuelve lista vacía")
    void archivoInexistente(@TempDir Path tempDir) {
        CatalogoBinario repo = new CatalogoBinario();
        List<Producto> leidos = repo.cargar(tempDir.resolve("no-existe.bin"));
        assertTrue(leidos.isEmpty());
    }

    @Test
    @DisplayName("Archivo corrupto lanza PersistenciaException")
    void archivoCorrupto(@TempDir Path tempDir) throws IOException {
        Path corrupto = tempDir.resolve("corrupto.bin");
        Files.writeString(corrupto, "esto no es un stream serializado válido");
        CatalogoBinario repo = new CatalogoBinario();
        assertThrows(PersistenciaException.class, () -> repo.cargar(corrupto));
    }

    @Test
    @DisplayName("Valida argumentos de Producto y CatalogoBinario")
    void validaciones(@TempDir Path tempDir) {
        assertThrows(IllegalArgumentException.class, () -> new Producto("", "Nombre", 10));
        assertThrows(IllegalArgumentException.class, () -> new Producto("C1", "Nombre", -1));
        CatalogoBinario repo = new CatalogoBinario();
        assertThrows(IllegalArgumentException.class, () -> repo.guardar(null, List.of()));
        assertThrows(IllegalArgumentException.class, () -> repo.guardar(tempDir.resolve("a.bin"), null));
    }
}
