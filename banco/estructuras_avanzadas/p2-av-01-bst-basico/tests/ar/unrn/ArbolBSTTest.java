package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ArbolBSTTest {

    @Test
    @DisplayName("Inserta sin duplicados y verifica recorridos inorden, preorden y postorden")
    void recorridosEInsercion() {
        ArbolBST<Integer> bst = new ArbolBST<>();
        assertTrue(bst.insertar(10));
        assertTrue(bst.insertar(5));
        assertTrue(bst.insertar(15));
        assertTrue(bst.insertar(2));
        assertTrue(bst.insertar(7));
        assertFalse(bst.insertar(5));

        assertEquals(5, bst.tamanio());
        assertEquals(List.of(2, 5, 7, 10, 15), bst.inorden());
        assertEquals(List.of(10, 5, 2, 7, 15), bst.preorden());
        assertEquals(List.of(2, 7, 5, 15, 10), bst.postorden());
    }

    @Test
    @DisplayName("Busca elementos y calcula mínimo y máximo")
    void busquedaMinMax() {
        ArbolBST<String> bst = new ArbolBST<>();
        bst.insertar("m");
        bst.insertar("a");
        bst.insertar("z");
        bst.insertar("k");

        assertTrue(bst.contiene("k"));
        assertFalse(bst.contiene("x"));
        assertFalse(bst.contiene(null));
        assertEquals("a", bst.minimo());
        assertEquals("z", bst.maximo());
    }

    @Test
    @DisplayName("Árbol vacío devuelve listas vacías y lanza excepciones en min/max")
    void arbolVacio() {
        ArbolBST<Integer> bst = new ArbolBST<>();
        assertTrue(bst.estaVacio());
        assertTrue(bst.inorden().isEmpty());
        assertThrows(IllegalStateException.class, bst::minimo);
        assertThrows(IllegalStateException.class, bst::maximo);
    }

    @Test
    @DisplayName("Rechaza inserción de valor nulo")
    void rechazaNull() {
        ArbolBST<Integer> bst = new ArbolBST<>();
        assertThrows(IllegalArgumentException.class, () -> bst.insertar(null));
    }
}
