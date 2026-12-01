package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MementoEditorTest {
    @Test
    @DisplayName("Guarda y restaura múltiples snapshots en orden LIFO")
    void guardarYRestaurar() {
        var editor = new EditorDocumento();
        var historial = new HistorialVersiones();

        editor.escribir("Hola");
        editor.moverCursor(2);
        historial.guardarSnapshot(editor.guardar());

        editor.escribir(" mundo");
        assertEquals("Hola mundo", editor.contenido());

        editor.restaurar(historial.deshacerUltimo().orElseThrow());
        assertEquals("Hola", editor.contenido());
        assertEquals(2, editor.cursor());
    }

    @Test
    @DisplayName("Historial vacío devuelve Optional.empty()")
    void historialVacio() {
        var historial = new HistorialVersiones();
        assertTrue(historial.deshacerUltimo().isEmpty());
        assertEquals(0, historial.cantidadSnapshots());
    }

    @Test
    @DisplayName("Mover cursor fuera de rango lanza IllegalArgumentException")
    void cursorFueraRango() {
        var editor = new EditorDocumento();
        editor.escribir("abc");
        assertThrows(IllegalArgumentException.class, () -> editor.moverCursor(4));
        assertThrows(IllegalArgumentException.class, () -> editor.moverCursor(-1));
    }

    @Test
    @DisplayName("Deshacer decrementa cantidad de snapshots")
    void decrementaSnapshots() {
        var editor = new EditorDocumento();
        var historial = new HistorialVersiones();
        historial.guardarSnapshot(editor.guardar());
        historial.guardarSnapshot(editor.guardar());
        assertEquals(2, historial.cantidadSnapshots());
        historial.deshacerUltimo();
        assertEquals(1, historial.cantidadSnapshots());
    }
}
