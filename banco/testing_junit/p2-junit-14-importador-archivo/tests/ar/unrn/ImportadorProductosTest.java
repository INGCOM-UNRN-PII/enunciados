package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ImportadorProductosTest {

    private final ImportadorProductos importador = new ImportadorProductos();

    @Test
    @DisplayName("Importa productos válidos ignorando líneas vacías")
    void importaProductosValidos(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("productos.txt");
        Files.writeString(archivo, "P1|Teclado|15000\n\nP2|Mouse|8500.5\n");

        List<ProductoImportado> esperado = List.of(
            new ProductoImportado("P1", "Teclado", 15000.0),
            new ProductoImportado("P2", "Mouse", 8500.5)
        );
        assertIterableEquals(esperado, importador.importar(archivo));
    }

    @Test
    @DisplayName("Archivo vacío devuelve lista vacía")
    void archivoVacio(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("vacio.txt");
        Files.writeString(archivo, "");
        assertTrue(importador.importar(archivo).isEmpty());
    }

    @Test
    @DisplayName("Lanza excepción si el archivo no existe")
    void archivoInexistente(@TempDir Path tempDir) {
        Path inexistente = tempDir.resolve("no_esta.txt");
        assertThrows(IllegalArgumentException.class, () -> importador.importar(inexistente));
    }

    @Test
    @DisplayName("Lanza excepción ante precio no positivo o formato erróneo")
    void formatoErroneo(@TempDir Path tempDir) throws IOException {
        Path archivo = tempDir.resolve("mal.txt");
        Files.writeString(archivo, "P1|Teclado|-10\n");
        assertThrows(IllegalArgumentException.class, () -> importador.importar(archivo));
    }
}
