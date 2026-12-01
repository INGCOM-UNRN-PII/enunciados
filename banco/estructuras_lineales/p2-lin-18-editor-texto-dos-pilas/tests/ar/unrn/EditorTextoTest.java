package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EditorTextoTest {

    @Test
    @DisplayName("Escribir y mover cursor inserta en la posición correcta")
    void escribirYMover() {
        EditorTexto ed = new EditorTexto();
        for (char c : "hola".toCharArray()) ed.escribir(c);
        assertEquals(4, ed.posicionCursor());
        assertTrue(ed.moverIzquierda());
        assertTrue(ed.moverIzquierda());
        ed.escribir('X');
        assertEquals("hoXla", ed.contenido());
        assertEquals(3, ed.posicionCursor());
    }

    @Test
    @DisplayName("Borrar elimina carácter a la izquierda del cursor")
    void borrarCaracter() {
        EditorTexto ed = new EditorTexto();
        for (char c : "abc".toCharArray()) ed.escribir(c);
        assertTrue(ed.moverIzquierda());
        assertTrue(ed.borrar());
        assertEquals("ac", ed.contenido());
        assertTrue(ed.moverDerecha());
        assertEquals(2, ed.posicionCursor());
    }

    @Test
    @DisplayName("Movimientos y borrado en extremos devuelven false")
    void limitesCursor() {
        EditorTexto ed = new EditorTexto();
        assertFalse(ed.borrar());
        assertFalse(ed.moverIzquierda());
        assertFalse(ed.moverDerecha());
        ed.escribir('a');
        assertFalse(ed.moverDerecha());
        assertTrue(ed.moverIzquierda());
        assertFalse(ed.moverIzquierda());
        assertFalse(ed.borrar());
    }

    @Test
    @DisplayName("contenido() no altera el estado ni la posición del cursor")
    void contenidoNoAlteraEstado() {
        EditorTexto ed = new EditorTexto();
        ed.escribir('1');
        ed.escribir('2');
        ed.moverIzquierda();
        assertEquals("12", ed.contenido());
        assertEquals(1, ed.posicionCursor());
        ed.escribir('9');
        assertEquals("192", ed.contenido());
    }
}
