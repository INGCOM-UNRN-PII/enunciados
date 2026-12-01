package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ArbolNarioTest {
    @Test
    @DisplayName("Recorridos preorden y por niveles")
    void recorridos() {
        ArbolNario<String> arbol = new ArbolNario<>("A");
        NodoArbol<String> b = arbol.raiz().agregarHijo("B");
        arbol.raiz().agregarHijo("C");
        b.agregarHijo("D");
        b.agregarHijo("E");

        assertEquals(List.of("A", "B", "D", "E", "C"), arbol.preorden());
        assertEquals(List.of("A", "B", "C", "D", "E"), arbol.porNiveles());
        assertEquals(3, arbol.altura());
        assertEquals(5, arbol.cantidadNodos());
    }

    @Test
    @DisplayName("Árbol con solo raíz tiene altura 1 y 1 nodo")
    void soloRaiz() {
        ArbolNario<Integer> arbol = new ArbolNario<>(42);
        assertEquals(1, arbol.altura());
        assertEquals(1, arbol.cantidadNodos());
    }

    @Test
    @DisplayName("Buscar encuentra nodo coincidente o retorna vacío")
    void buscar() {
        ArbolNario<Integer> arbol = new ArbolNario<>(1);
        arbol.raiz().agregarHijo(2).agregarHijo(4);
        arbol.raiz().agregarHijo(3);

        assertEquals(4, arbol.buscar(v -> v > 3).orElseThrow().valor());
        assertTrue(arbol.buscar(v -> v > 100).isEmpty());
    }

    @Test
    @DisplayName("Rechaza valores nulos y predicado nulo")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new ArbolNario<>(null));
        ArbolNario<String> a = new ArbolNario<>("raiz");
        assertThrows(IllegalArgumentException.class, () -> a.raiz().agregarHijo(null));
        assertThrows(IllegalArgumentException.class, () -> a.buscar(null));
    }
}
