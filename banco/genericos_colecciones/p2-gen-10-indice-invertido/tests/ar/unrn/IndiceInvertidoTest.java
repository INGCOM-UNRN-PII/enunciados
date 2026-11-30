package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class IndiceInvertidoTest {

    @Test
    @DisplayName("Indexa y busca documentos por una clave")
    void buscaPorClave() {
        IndiceInvertido<String, String> idx = new IndiceInvertido<>();
        idx.indexar("java", "doc1");
        idx.indexar("java", "doc2");
        assertEquals(Set.of("doc1", "doc2"), idx.buscar("java"));
        assertTrue(idx.buscar("rust").isEmpty());
    }

    @Test
    @DisplayName("buscarTodas calcula la intersección entre múltiples claves")
    void interseccionClaves() {
        IndiceInvertido<String, String> idx = new IndiceInvertido<>();
        idx.indexar("java", "doc1");
        idx.indexar("java", "doc2");
        idx.indexar("oop", "doc2");
        idx.indexar("oop", "doc3");

        assertEquals(Set.of("doc2"), idx.buscarTodas(List.of("java", "oop")));
        assertTrue(idx.buscarTodas(List.of("java", "inexistente")).isEmpty());
    }

    @Test
    @DisplayName("buscarTodas con colección vacía devuelve conjunto vacío")
    void clavesVacias() {
        IndiceInvertido<String, String> idx = new IndiceInvertido<>();
        assertTrue(idx.buscarTodas(List.of()).isEmpty());
    }

    @Test
    @DisplayName("Rechaza claves o valores nulos")
    void rechazaNulos() {
        IndiceInvertido<String, String> idx = new IndiceInvertido<>();
        assertThrows(NullPointerException.class, () -> idx.indexar(null, "doc1"));
        assertThrows(NullPointerException.class, () -> idx.indexar("java", null));
    }
}
