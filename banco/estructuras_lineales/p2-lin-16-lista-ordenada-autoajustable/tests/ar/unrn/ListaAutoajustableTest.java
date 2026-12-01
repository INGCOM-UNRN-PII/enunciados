package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ListaAutoajustableTest {

    @Test
    @DisplayName("Buscar un elemento lo mueve al frente de la lista")
    void buscarMueveAlFrente() {
        ListaAutoajustable<String> lista = new ListaAutoajustable<>();
        lista.agregar("A");
        lista.agregar("B");
        lista.agregar("C");
        assertTrue(lista.buscar("C"));
        assertEquals(List.of("C", "A", "B"), lista.aLista());
        assertTrue(lista.buscar("B"));
        assertEquals(List.of("B", "C", "A"), lista.aLista());
    }

    @Test
    @DisplayName("No inserta duplicados y buscar inexistente devuelve false")
    void sinDuplicadosYNoEncontrado() {
        ListaAutoajustable<Integer> lista = new ListaAutoajustable<>();
        lista.agregar(10);
        lista.agregar(20);
        lista.agregar(10);
        assertEquals(2, lista.tamanio());
        assertFalse(lista.buscar(99));
        assertEquals(List.of(10, 20), lista.aLista());
    }

    @Test
    @DisplayName("Elimina correctamente cabeza, medio y último")
    void eliminarElementos() {
        ListaAutoajustable<String> lista = new ListaAutoajustable<>();
        lista.agregar("X");
        lista.agregar("Y");
        lista.agregar("Z");
        assertTrue(lista.eliminar("Y"));
        assertTrue(lista.eliminar("X"));
        assertTrue(lista.eliminar("Z"));
        assertFalse(lista.eliminar("Z"));
        assertEquals(0, lista.tamanio());
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException al agregar o buscar null")
    void nullLanzaExcepcion() {
        ListaAutoajustable<String> lista = new ListaAutoajustable<>();
        assertThrows(IllegalArgumentException.class, () -> lista.agregar(null));
        assertThrows(IllegalArgumentException.class, () -> lista.buscar(null));
    }
}
