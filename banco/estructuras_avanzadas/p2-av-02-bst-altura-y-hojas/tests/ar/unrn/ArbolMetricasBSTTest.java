package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ArbolMetricasBSTTest {

    @Test
    @DisplayName("Árbol vacío tiene altura -1, 0 hojas y 0 nodos")
    void arbolVacio() {
        ArbolMetricasBST<Integer> bst = new ArbolMetricasBST<>();
        assertEquals(-1, bst.altura());
        assertEquals(0, bst.contarHojas());
        assertEquals(0, bst.contarNodos());
        assertEquals(-1, bst.nivelDe(10));
        assertTrue(bst.recorridoPorNiveles().isEmpty());
    }

    @Test
    @DisplayName("Árbol con un solo nodo tiene altura 0 y 1 hoja")
    void unSoloNodo() {
        ArbolMetricasBST<Integer> bst = new ArbolMetricasBST<>();
        bst.insertar(10);
        assertEquals(0, bst.altura());
        assertEquals(1, bst.contarHojas());
        assertEquals(0, bst.nivelDe(10));
    }

    @Test
    @DisplayName("Calcula altura, hojas, niveles y recorrido por niveles en árbol completo")
    void metricasVarias() {
        ArbolMetricasBST<Integer> bst = new ArbolMetricasBST<>();
        for (int v : List.of(10, 5, 15, 3, 7, 12, 20, 1)) {
            bst.insertar(v);
        }
        assertEquals(3, bst.altura());
        assertEquals(4, bst.contarHojas());
        assertEquals(8, bst.contarNodos());
        assertEquals(2, bst.nivelDe(7));
        assertEquals(3, bst.nivelDe(1));
        assertEquals(-1, bst.nivelDe(99));
        assertEquals(List.of(10, 5, 15, 3, 7, 12, 20, 1), bst.recorridoPorNiveles());
    }

    @Test
    @DisplayName("Rechaza valores nulos al insertar")
    void rechazaNull() {
        ArbolMetricasBST<String> bst = new ArbolMetricasBST<>();
        assertThrows(IllegalArgumentException.class, () -> bst.insertar(null));
    }
}
