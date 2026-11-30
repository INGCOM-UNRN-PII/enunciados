package ar.unrn.arreglos.basico;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para ArregloGenérico")
public class ArregloGenericoTest {

    @Test
    @DisplayName("Constructor con tamaño inicializa correctamente")
    void constructorTamano() {
        ArregloGenerico<Integer> arreglo = new ArregloGenerico<>(5);
        assertEquals(5, arreglo.largo());
        assertNull(arreglo.obtener(0));
        assertNull(arreglo.obtener(4));
    }

    @Test
    @DisplayName("Constructor con arreglo inicializa con elementos")
    void constructorArreglo() {
        Integer[] inicial = {10, 20, 30};
        ArregloGenerico<Integer> arreglo = new ArregloGenerico<>(inicial);
        assertEquals(3, arreglo.largo());
        assertEquals(10, arreglo.obtener(0));
        assertEquals(20, arreglo.obtener(1));
        assertEquals(30, arreglo.obtener(2));
    }

    @Test
    @DisplayName("Constructor de copia crea una instancia independiente")
    void constructorCopia() {
        ArregloGenerico<String> original = new ArregloGenerico<>(2);
        original.modificar(0, "A");
        
        ArregloGenerico<String> copia = new ArregloGenerico<>(original);
        assertEquals(original.largo(), copia.largo());
        assertEquals("A", copia.obtener(0));
        
        copia.modificar(0, "B");
        assertEquals("A", original.obtener(0), "La modificación en la copia no debe afectar al original");
    }

    @Test
    @DisplayName("modificar y obtener funcionan correctamente")
    void modificarYObtener() {
        ArregloGenerico<Double> arreglo = new ArregloGenerico<>(3);
        arreglo.modificar(1, 10.5);
        assertEquals(10.5, arreglo.obtener(1));
    }

    @Test
    @DisplayName("comoArreglo devuelve una copia del contenido")
    void comoArreglo() {
        Integer[] inicial = {1, 2, 3};
        ArregloGenerico<Integer> arreglo = new ArregloGenerico<>(inicial);
        Integer[] resultado = arreglo.comoArreglo();
        
        assertArrayEquals(inicial, resultado);
        assertNotSame(inicial, resultado, "Debe devolver una referencia distinta");
        
        resultado[0] = 99;
        assertEquals(1, arreglo.obtener(0), "Modificar el arreglo devuelto no debe afectar al interno");
    }

    @Test
    @DisplayName("toString tiene el formato correcto {1, 2, 3}")
    void testToString() {
        ArregloGenerico<Integer> arreglo = new ArregloGenerico<>(3);
        arreglo.modificar(0, 1);
        arreglo.modificar(1, 2);
        arreglo.modificar(2, 3);
        assertEquals("{1, 2, 3}", arreglo.toString());
    }

    @Test
    @DisplayName("Iterable e Iterator funcionan correctamente")
    void testIterator() {
        ArregloGenerico<String> arreglo = new ArregloGenerico<>(2);
        arreglo.modificar(0, "Hola");
        arreglo.modificar(1, "Mundo");
        
        Iterator<String> it = arreglo.iterator();
        assertTrue(it.hasNext());
        assertEquals("Hola", it.next());
        assertTrue(it.hasNext());
        assertEquals("Mundo", it.next());
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    @DisplayName("Iterator no permite remove")
    void testIteratorRemove() {
        ArregloGenerico<Integer> arreglo = new ArregloGenerico<>(1);
        Iterator<Integer> it = arreglo.iterator();
        assertThrows(UnsupportedOperationException.class, it::remove);
    }

    @Test
    @DisplayName("Manejo de elementos null")
    void testNullElements() {
        ArregloGenerico<Object> arreglo = new ArregloGenerico<>(2);
        arreglo.modificar(0, null);
        assertNull(arreglo.obtener(0));
        assertEquals("{null, null}", arreglo.toString());
    }
}
