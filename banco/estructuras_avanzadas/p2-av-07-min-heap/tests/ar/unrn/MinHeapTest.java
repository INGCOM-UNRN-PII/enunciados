package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MinHeapTest {

    @Test
    @DisplayName("Inserta elementos y los extrae en orden ascendente")
    void insertarYExtraer() {
        MinHeap<Integer> heap = new MinHeap<>();
        heap.insertar(25);
        heap.insertar(10);
        heap.insertar(30);
        heap.insertar(5);
        heap.insertar(15);

        assertEquals(5, heap.verMinimo());
        assertEquals(5, heap.extraerMinimo());
        assertEquals(10, heap.extraerMinimo());
        assertEquals(15, heap.extraerMinimo());
        assertEquals(25, heap.extraerMinimo());
        assertEquals(30, heap.extraerMinimo());
        assertTrue(heap.estaVacio());
    }

    @Test
    @DisplayName("Constructor heapify construye montículo válido desde lista desordenada")
    void constructorHeapify() {
        MinHeap<Integer> heap = new MinHeap<>(List.of(9, 4, 7, 1, 8, 2));
        assertEquals(6, heap.tamanio());
        assertEquals(1, heap.extraerMinimo());
        assertEquals(2, heap.extraerMinimo());
        assertEquals(4, heap.extraerMinimo());
    }

    @Test
    @DisplayName("Soporta elementos duplicados")
    void duplicados() {
        MinHeap<Integer> heap = new MinHeap<>();
        heap.insertar(3);
        heap.insertar(1);
        heap.insertar(3);
        heap.insertar(1);
        assertEquals(1, heap.extraerMinimo());
        assertEquals(1, heap.extraerMinimo());
        assertEquals(3, heap.extraerMinimo());
        assertEquals(3, heap.extraerMinimo());
    }

    @Test
    @DisplayName("Lanza excepciones ante heap vacío o elementos nulos")
    void excepciones() {
        MinHeap<String> heap = new MinHeap<>();
        assertThrows(IllegalStateException.class, heap::extraerMinimo);
        assertThrows(IllegalStateException.class, heap::verMinimo);
        assertThrows(IllegalArgumentException.class, () -> heap.insertar(null));
        assertThrows(IllegalArgumentException.class, () -> new MinHeap<String>(null));
    }
}
