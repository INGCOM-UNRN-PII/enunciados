package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class ListaConCentinelaTest {

    @Test
    @DisplayName("Agrega y elimina por ambos extremos")
    void extremos() {
        ListaConCentinela<String> lista = new ListaConCentinela<>();
        lista.agregarPrimero("B");
        lista.agregarPrimero("A");
        lista.agregarUltimo("C");
        assertEquals(3, lista.tamanio());
        assertEquals("A", lista.eliminarPrimero());
        assertEquals("C", lista.eliminarUltimo());
        assertEquals("B", lista.eliminarPrimero());
        assertTrue(lista.estaVacia());
    }

    @Test
    @DisplayName("contiene encuentra elementos y maneja null sin fallar")
    void contiene() {
        ListaConCentinela<Integer> lista = new ListaConCentinela<>();
        lista.agregarUltimo(10);
        lista.agregarUltimo(20);
        assertTrue(lista.contiene(10));
        assertTrue(lista.contiene(20));
        assertFalse(lista.contiene(30));
        assertFalse(lista.contiene(null));
    }

    @Test
    @DisplayName("Lanza NoSuchElementException al eliminar en lista vacía")
    void eliminarVacia() {
        ListaConCentinela<Integer> lista = new ListaConCentinela<>();
        assertThrows(NoSuchElementException.class, lista::eliminarPrimero);
        assertThrows(NoSuchElementException.class, lista::eliminarUltimo);
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException al insertar null")
    void insertarNull() {
        ListaConCentinela<Integer> lista = new ListaConCentinela<>();
        assertThrows(IllegalArgumentException.class, () -> lista.agregarPrimero(null));
        assertThrows(IllegalArgumentException.class, () -> lista.agregarUltimo(null));
    }
}
