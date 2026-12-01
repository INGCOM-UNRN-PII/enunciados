package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TrieTest {

    @Test
    @DisplayName("Inserta palabras, verifica pertenencia y autocompleta ordenado")
    void insertarYAutocompletar() {
        Trie trie = new Trie();
        trie.insertar("casa");
        trie.insertar("casamiento");
        trie.insertar("auto");
        trie.insertar("carta");
        trie.insertar("casa");
        assertEquals(4, trie.tamanio());
        assertTrue(trie.contiene("casa"));
        assertFalse(trie.contiene("cas"));
        assertTrue(trie.empiezaCon("cas"));
        assertEquals(List.of("carta", "casa", "casamiento"), trie.autocompletar("ca"));
    }

    @Test
    @DisplayName("Elimina palabra sin afectar prefijos compartidos")
    void eliminarPalabra() {
        Trie trie = new Trie();
        trie.insertar("sol");
        trie.insertar("soldado");
        assertTrue(trie.eliminar("sol"));
        assertFalse(trie.contiene("sol"));
        assertTrue(trie.contiene("soldado"));
        assertFalse(trie.eliminar("sol"));
        assertEquals(1, trie.tamanio());
    }

    @Test
    @DisplayName("Autocompletar con prefijo inexistente devuelve lista vacía")
    void prefijoInexistente() {
        Trie trie = new Trie();
        trie.insertar("java");
        assertEquals(List.of(), trie.autocompletar("py"));
        assertFalse(trie.empiezaCon(null));
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException ante entradas nulas o vacías")
    void validaciones() {
        Trie trie = new Trie();
        assertThrows(IllegalArgumentException.class, () -> trie.insertar(null));
        assertThrows(IllegalArgumentException.class, () -> trie.insertar(""));
        assertThrows(IllegalArgumentException.class, () -> trie.autocompletar(null));
    }
}
