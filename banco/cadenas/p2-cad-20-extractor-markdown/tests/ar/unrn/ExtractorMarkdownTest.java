package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ExtractorMarkdownTest {
    @Test
    @DisplayName("Extrae títulos de niveles 1 a 6 ignorando # sin espacio")
    void titulos() {
        String md = "# Principal\nTexto\n### Subtitulo  \n#tag\n####### Demasiados";
        assertEquals(List.of("Principal", "Subtitulo"), ExtractorMarkdown.extraerTitulos(md));
    }

    @Test
    @DisplayName("Extrae URLs de enlaces ignorando imágenes")
    void enlaces() {
        String md = "Ver [UNRN](https://unrn.edu.ar) y ![logo](logo.png) o [Docs](https://docs.unrn.edu.ar).";
        assertEquals(List.of("https://unrn.edu.ar", "https://docs.unrn.edu.ar"), ExtractorMarkdown.extraerEnlaces(md));
    }

    @Test
    @DisplayName("Maneja documento vacío")
    void vacio() {
        assertTrue(ExtractorMarkdown.extraerTitulos("").isEmpty());
        assertTrue(ExtractorMarkdown.extraerEnlaces("").isEmpty());
    }

    @Test
    @DisplayName("Rechaza entrada nula")
    void nulo() {
        assertThrows(IllegalArgumentException.class, () -> ExtractorMarkdown.extraerTitulos(null));
        assertThrows(IllegalArgumentException.class, () -> ExtractorMarkdown.extraerEnlaces(null));
    }
}
