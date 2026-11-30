package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EditorCommandTest {
    @Test
    @DisplayName("Ejecuta, deshace y rehace comandos de escritura y borrado")
    void undoRedo() {
        DocumentoTexto doc = new DocumentoTexto();
        HistorialComandos hist = new HistorialComandos();

        hist.ejecutar(new ComandoEscribir(doc, "Hola "));
        hist.ejecutar(new ComandoEscribir(doc, "Mundo"));
        assertEquals("Hola Mundo", doc.contenido());

        hist.ejecutar(new ComandoBorrar(doc, 5));
        assertEquals("Hola ", doc.contenido());

        assertTrue(hist.deshacer());
        assertEquals("Hola Mundo", doc.contenido());

        assertTrue(hist.rehacer());
        assertEquals("Hola ", doc.contenido());
    }

    @Test
    @DisplayName("Ejecutar un nuevo comando limpia la pila de rehacer")
    void limpiaRedoAlEjecutarNuevo() {
        DocumentoTexto doc = new DocumentoTexto();
        HistorialComandos hist = new HistorialComandos();
        hist.ejecutar(new ComandoEscribir(doc, "A"));
        hist.deshacer();
        hist.ejecutar(new ComandoEscribir(doc, "B"));
        assertFalse(hist.rehacer());
        assertEquals("B", doc.contenido());
    }

    @Test
    @DisplayName("Deshacer o rehacer con pilas vacías devuelve false")
    void pilasVacias() {
        HistorialComandos hist = new HistorialComandos();
        assertFalse(hist.deshacer());
        assertFalse(hist.rehacer());
    }

    @Test
    @DisplayName("Borrar más caracteres que la longitud del documento no falla")
    void borrarMasQueLongitud() {
        DocumentoTexto doc = new DocumentoTexto();
        HistorialComandos hist = new HistorialComandos();
        hist.ejecutar(new ComandoEscribir(doc, "ABC"));
        hist.ejecutar(new ComandoBorrar(doc, 10));
        assertEquals("", doc.contenido());
        hist.deshacer();
        assertEquals("ABC", doc.contenido());
    }
}
