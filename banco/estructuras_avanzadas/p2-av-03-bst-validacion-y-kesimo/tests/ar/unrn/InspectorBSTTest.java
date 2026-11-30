package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InspectorBSTTest {
    private final InspectorBST inspector = new InspectorBST();

    @Test
    @DisplayName("Valida árbol BST correcto y árbol vacío")
    void validaCorrecto() {
        assertTrue(inspector.esBSTValido(null));

        NodoArbol raiz = new NodoArbol(10);
        raiz.izquierdo = new NodoArbol(5);
        raiz.derecho = new NodoArbol(15);
        raiz.izquierdo.izquierdo = new NodoArbol(2);
        raiz.izquierdo.derecho = new NodoArbol(8);
        assertTrue(inspector.esBSTValido(raiz));
    }

    @Test
    @DisplayName("Detecta violación sutil de BST en subárbol profundo")
    void detectaViolacionProfunda() {
        NodoArbol raiz = new NodoArbol(10);
        raiz.izquierdo = new NodoArbol(5);
        raiz.derecho = new NodoArbol(15);
        raiz.izquierdo.derecho = new NodoArbol(12); // > 10 en subárbol izquierdo!
        assertFalse(inspector.esBSTValido(raiz));
    }

    @Test
    @DisplayName("Encuentra el k-ésimo elemento menor")
    void kEsimoMenor() {
        NodoArbol raiz = new NodoArbol(20);
        raiz.izquierdo = new NodoArbol(10);
        raiz.derecho = new NodoArbol(30);
        raiz.izquierdo.izquierdo = new NodoArbol(5);
        raiz.izquierdo.derecho = new NodoArbol(15);

        assertEquals(5, inspector.kEsimoMenor(raiz, 1));
        assertEquals(15, inspector.kEsimoMenor(raiz, 3));
        assertEquals(30, inspector.kEsimoMenor(raiz, 5));
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException cuando k está fuera de rango o el árbol no es BST")
    void erroresKEsimo() {
        NodoArbol raiz = new NodoArbol(10);
        raiz.izquierdo = new NodoArbol(5);
        assertThrows(IllegalArgumentException.class, () -> inspector.kEsimoMenor(raiz, 0));
        assertThrows(IllegalArgumentException.class, () -> inspector.kEsimoMenor(raiz, 3));

        NodoArbol invalido = new NodoArbol(10);
        invalido.izquierdo = new NodoArbol(20);
        assertThrows(IllegalArgumentException.class, () -> inspector.kEsimoMenor(invalido, 1));
    }
}
