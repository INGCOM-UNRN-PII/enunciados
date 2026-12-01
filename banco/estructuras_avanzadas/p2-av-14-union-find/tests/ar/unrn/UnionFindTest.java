package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UnionFindTest {

    @Test
    @DisplayName("Une componentes y consulta conectividad")
    void unirYConectados() {
        UnionFind uf = new UnionFind(5);
        assertEquals(5, uf.cantidadComponentes());
        assertTrue(uf.unir(0, 1));
        assertTrue(uf.unir(1, 2));
        assertFalse(uf.unir(0, 2));
        assertTrue(uf.conectados(0, 2));
        assertFalse(uf.conectados(0, 3));
        assertEquals(3, uf.cantidadComponentes());
    }

    @Test
    @DisplayName("Unión en cadena reduce componentes a 1")
    void cadenaCompleta() {
        UnionFind uf = new UnionFind(4);
        uf.unir(0, 1);
        uf.unir(2, 3);
        uf.unir(1, 3);
        assertEquals(1, uf.cantidadComponentes());
        assertEquals(uf.encontrar(0), uf.encontrar(3));
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException con tamaño inválido")
    void tamanoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new UnionFind(0));
        assertThrows(IllegalArgumentException.class, () -> new UnionFind(-3));
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException con índices fuera de rango")
    void indicesInvalidos() {
        UnionFind uf = new UnionFind(3);
        assertThrows(IllegalArgumentException.class, () -> uf.encontrar(-1));
        assertThrows(IllegalArgumentException.class, () -> uf.encontrar(3));
        assertThrows(IllegalArgumentException.class, () -> uf.unir(0, 5));
    }
}
