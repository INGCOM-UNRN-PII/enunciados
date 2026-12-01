package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class MaxHeapActualizableTest {

    @Test
    @DisplayName("Extrae elementos en orden decreciente de prioridad")
    void extraeMaximo() {
        MaxHeapActualizable<String> heap = new MaxHeapActualizable<>();
        heap.insertar("A", 10);
        heap.insertar("B", 30);
        heap.insertar("C", 20);
        assertEquals("B", heap.verMaximo());
        assertEquals("B", heap.extraerMaximo());
        assertEquals("C", heap.extraerMaximo());
        assertEquals("A", heap.extraerMaximo());
        assertEquals(0, heap.tamanio());
    }

    @Test
    @DisplayName("Actualizar prioridad reordena correctamente hacia arriba y abajo")
    void actualizarPrioridad() {
        MaxHeapActualizable<String> heap = new MaxHeapActualizable<>();
        heap.insertar("T1", 10);
        heap.insertar("T2", 20);
        heap.insertar("T3", 30);
        heap.actualizarPrioridad("T1", 50);
        assertEquals("T1", heap.verMaximo());
        heap.actualizarPrioridad("T1", 5);
        assertEquals("T3", heap.verMaximo());
    }

    @Test
    @DisplayName("Rechaza claves nulas o duplicadas")
    void rechazaDuplicadosYNulos() {
        MaxHeapActualizable<String> heap = new MaxHeapActualizable<>();
        heap.insertar("X", 1);
        assertThrows(IllegalArgumentException.class, () -> heap.insertar("X", 2));
        assertThrows(IllegalArgumentException.class, () -> heap.insertar(null, 2));
    }

    @Test
    @DisplayName("Operaciones sobre elementos o heap inexistentes lanzan NoSuchElementException")
    void excepcionesNoEncontrado() {
        MaxHeapActualizable<String> heap = new MaxHeapActualizable<>();
        assertThrows(NoSuchElementException.class, heap::extraerMaximo);
        assertThrows(NoSuchElementException.class, heap::verMaximo);
        assertThrows(NoSuchElementException.class, () -> heap.actualizarPrioridad("Z", 9));
    }
}
