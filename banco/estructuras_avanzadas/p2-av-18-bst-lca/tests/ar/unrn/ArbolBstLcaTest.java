package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class ArbolBstLcaTest {

    private ArbolBstLca<Integer> crearArbol() {
        ArbolBstLca<Integer> bst = new ArbolBstLca<>();
        for (int v : new int[]{20, 10, 30, 5, 15, 25, 35}) {
            bst.insertar(v);
        }
        return bst;
    }

    @Test
    @DisplayName("Calcula LCA entre nodos de distintos subárboles y mismo subárbol")
    void lcaCorrecto() {
        ArbolBstLca<Integer> bst = crearArbol();
        assertEquals(20, bst.lca(5, 35));
        assertEquals(10, bst.lca(5, 15));
        assertEquals(10, bst.lca(10, 15));
    }

    @Test
    @DisplayName("Calcula distancia en aristas entre nodos")
    void distanciaCorrecta() {
        ArbolBstLca<Integer> bst = crearArbol();
        assertEquals(4, bst.distancia(5, 35));
        assertEquals(2, bst.distancia(5, 15));
        assertEquals(0, bst.distancia(20, 20));
    }

    @Test
    @DisplayName("Lanza NoSuchElementException si alguna clave no está en el árbol")
    void claveInexistente() {
        ArbolBstLca<Integer> bst = crearArbol();
        assertThrows(NoSuchElementException.class, () -> bst.lca(5, 99));
        assertThrows(NoSuchElementException.class, () -> bst.distancia(99, 5));
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException ante valores nulos")
    void valoresNulos() {
        ArbolBstLca<Integer> bst = crearArbol();
        assertThrows(IllegalArgumentException.class, () -> bst.insertar(null));
        assertThrows(IllegalArgumentException.class, () -> bst.lca(null, 10));
    }
}
