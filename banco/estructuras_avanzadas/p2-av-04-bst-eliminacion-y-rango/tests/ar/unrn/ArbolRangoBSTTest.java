package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ArbolRangoBSTTest {

    @Test
    @DisplayName("Elimina nodo hoja, nodo con un hijo y nodo con dos hijos (raíz)")
    void eliminacionCompleta() {
        ArbolRangoBST<Integer> bst = new ArbolRangoBST<>();
        for (int v : List.of(20, 10, 30, 5, 15, 25, 35, 12)) {
            bst.insertar(v);
        }

        assertTrue(bst.eliminar(5));  // hoja
        assertTrue(bst.eliminar(15)); // un hijo (12)
        assertTrue(bst.eliminar(20)); // dos hijos (raíz)
        assertFalse(bst.eliminar(999));

        assertEquals(List.of(10, 12, 25, 30, 35), bst.inorden());
        assertFalse(bst.contiene(20));
    }

    @Test
    @DisplayName("Consulta elementos en rango cerrado [desde, hasta]")
    void busquedaEnRango() {
        ArbolRangoBST<Integer> bst = new ArbolRangoBST<>();
        for (int v : List.of(50, 20, 70, 10, 30, 60, 80)) {
            bst.insertar(v);
        }

        assertEquals(List.of(20, 30, 50, 60), bst.enRango(20, 65));
        assertTrue(bst.enRango(35, 45).isEmpty());
    }

    @Test
    @DisplayName("Valida rango inválido y valores nulos")
    void validaciones() {
        ArbolRangoBST<Integer> bst = new ArbolRangoBST<>();
        assertThrows(IllegalArgumentException.class, () -> bst.insertar(null));
        assertThrows(IllegalArgumentException.class, () -> bst.enRango(10, 5));
        assertThrows(IllegalArgumentException.class, () -> bst.enRango(null, 5));
    }

    @Test
    @DisplayName("Eliminar en árbol vacío retorna false")
    void eliminarVacio() {
        ArbolRangoBST<Integer> bst = new ArbolRangoBST<>();
        assertFalse(bst.eliminar(10));
        assertFalse(bst.eliminar(null));
    }
}
