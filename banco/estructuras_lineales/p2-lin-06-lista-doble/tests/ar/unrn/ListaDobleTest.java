package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ListaDobleTest {

    @Test
    @DisplayName("Agrega por ambos extremos y recorre adelante y atrás")
    void agregarYRecorrer() {
        ListaDoble<Integer> lista = new ListaDoble<>();
        lista.agregarFin(2);
        lista.agregarInicio(1);
        lista.agregarFin(3);
        lista.agregarFin(4);

        assertEquals(List.of(1, 2, 3, 4), lista.recorrerAdelante());
        assertEquals(List.of(4, 3, 2, 1), lista.recorrerAtras());
        assertEquals(4, lista.tamanio());
    }

    @Test
    @DisplayName("Elimina desde inicio y fin manteniendo consistencia de enlaces")
    void eliminarExtremos() {
        ListaDoble<String> lista = new ListaDoble<>();
        lista.agregarFin("A");
        lista.agregarFin("B");
        lista.agregarFin("C");

        assertEquals("A", lista.eliminarInicio());
        assertEquals("C", lista.eliminarFin());
        assertEquals(List.of("B"), lista.recorrerAdelante());
        assertEquals(List.of("B"), lista.recorrerAtras());
        assertEquals("B", lista.eliminarFin());
        assertTrue(lista.estaVacia());
    }

    @Test
    @DisplayName("Obtiene elementos por índice en ambos extremos")
    void obtenerPorIndice() {
        ListaDoble<String> lista = new ListaDoble<>();
        lista.agregarFin("uno");
        lista.agregarFin("dos");
        lista.agregarFin("tres");
        lista.agregarFin("cuatro");

        assertEquals("uno", lista.obtener(0));
        assertEquals("tres", lista.obtener(2));
        assertEquals("cuatro", lista.obtener(3));
    }

    @Test
    @DisplayName("Lanza excepciones en lista vacía o índices inválidos")
    void excepciones() {
        ListaDoble<String> lista = new ListaDoble<>();
        assertThrows(IllegalStateException.class, lista::eliminarInicio);
        assertThrows(IllegalStateException.class, lista::eliminarFin);
        assertThrows(IndexOutOfBoundsException.class, () -> lista.obtener(0));
        assertThrows(IllegalArgumentException.class, () -> lista.agregarInicio(null));
    }
}
