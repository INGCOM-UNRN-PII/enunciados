package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CatalogoXmlTest {
    @TempDir Path tempDir;

    @Test
    @DisplayName("Exporta e importa catálogo preservando caracteres especiales XML")
    void roundTripConEscape() throws IOException {
        Path xml = tempDir.resolve("catalogo.xml");
        var libros = List.of(
                new Libro("978-1", "A & B <Clean> \"Code\" 'v2'", 2020),
                new Libro("978-2", "Design Patterns", 1994)
        );
        var cat = new CatalogoXml();
        cat.exportar(xml, libros);
        assertEquals(libros, cat.importar(xml));
    }

    @Test
    @DisplayName("Exporta catálogo vacío como XML válido")
    void catalogoVacio() throws IOException {
        Path xml = tempDir.resolve("vacio.xml");
        var cat = new CatalogoXml();
        cat.exportar(xml, List.of());
        assertTrue(cat.importar(xml).isEmpty());
    }

    @Test
    @DisplayName("Archivo XML malformado lanza IOException")
    void xmlMalformado() throws IOException {
        Path xml = tempDir.resolve("roto.xml");
        Files.writeString(xml, "<catalogo><libro></catalogo>");
        assertThrows(IOException.class, () -> new CatalogoXml().importar(xml));
    }

    @Test
    @DisplayName("Archivo inexistente lanza IOException")
    void archivoInexistente() {
        assertThrows(IOException.class, () -> new CatalogoXml().importar(tempDir.resolve("no.xml")));
    }
}
