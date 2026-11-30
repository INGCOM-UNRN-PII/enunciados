package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class BufferFijoTest {

    @Test
    @DisplayName("Sobrescribe los elementos más antiguos al superar la capacidad")
    void sobrescribeMasAntiguo() {
        BufferFijo<String> buf = new BufferFijo<>(3);
        buf.agregar("A");
        buf.agregar("B");
        buf.agregar("C");
        buf.agregar("D");

        List<String> recorridos = new ArrayList<>();
        for (String s : buf) {
            recorridos.add(s);
        }
        assertEquals(3, buf.tamanio());
        assertIterableEquals(List.of("B", "C", "D"), recorridos);
    }

    @Test
    @DisplayName("Iterator lanza NoSuchElementException cuando se agota")
    void iteratorAgotado() {
        BufferFijo<Integer> buf = new BufferFijo<>(2);
        buf.agregar(10);
        Iterator<Integer> it = buf.iterator();
        assertTrue(it.hasNext());
        assertEquals(10, it.next());
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    @DisplayName("Buffer vacío tiene tamaño 0 y no tiene elementos")
    void bufferVacio() {
        BufferFijo<Integer> buf = new BufferFijo<>(2);
        assertEquals(0, buf.tamanio());
        assertFalse(buf.iterator().hasNext());
    }

    @Test
    @DisplayName("Rechaza capacidad no positiva y elementos nulos")
    void rechazaInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new BufferFijo<>(0));
        BufferFijo<String> buf = new BufferFijo<>(2);
        assertThrows(IllegalArgumentException.class, () -> buf.agregar(null));
    }
}
