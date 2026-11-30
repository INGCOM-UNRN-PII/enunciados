package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExtractorJavadocTest {
    @Test
    @DisplayName("Limpia bloque Javadoc multilínea")
    void multilinea() {
        String doc = "/**\n * Calcula el total.\n * @param x valor\n */";
        assertEquals("Calcula el total.\n@param x valor", ExtractorJavadoc.limpiarComentario(doc));
    }

    @Test
    @DisplayName("Limpia bloque Javadoc de una sola línea")
    void unaLinea() {
        assertEquals("Resumen breve.", ExtractorJavadoc.limpiarComentario("/** Resumen breve. */"));
    }

    @Test
    @DisplayName("Ignora líneas vacías internas")
    void lineasVacias() {
        String doc = "/**\n * Primera.\n *\n * Segunda.\n */";
        assertEquals("Primera.\nSegunda.", ExtractorJavadoc.limpiarComentario(doc));
    }

    @Test
    @DisplayName("Rechaza comentarios inválidos o nulos")
    void invalido() {
        assertThrows(IllegalArgumentException.class, () -> ExtractorJavadoc.limpiarComentario(null));
        assertThrows(IllegalArgumentException.class, () -> ExtractorJavadoc.limpiarComentario("/* no javadoc */"));
    }
}
