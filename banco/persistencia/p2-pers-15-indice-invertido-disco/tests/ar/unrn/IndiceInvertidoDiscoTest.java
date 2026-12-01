package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class IndiceInvertidoDiscoTest {
    @TempDir Path tempDir;

    @Test
    @DisplayName("Indexa documentos, persiste en disco y recarga en nueva instancia")
    void persisteYRecarga() throws IOException {
        Path idx = tempDir.resolve("indice.txt");
        var i1 = new IndiceInvertidoDisco(idx);
        i1.indexar("doc1", "Java y OOP en UNRN");
        i1.indexar("doc2", "Persistencia en Java con archivos");

        var i2 = new IndiceInvertidoDisco(idx);
        assertEquals(Set.of("doc1", "doc2"), i2.buscarTodos(List.of("java")));
        assertEquals(Set.of("doc1"), i2.buscarTodos(List.of("java", "oop")));
    }

    @Test
    @DisplayName("Búsqueda con palabra inexistente devuelve conjunto vacío")
    void palabraInexistente() throws IOException {
        var i = new IndiceInvertidoDisco(tempDir.resolve("idx.txt"));
        i.indexar("d1", "hola mundo");
        assertTrue(i.buscarTodos(List.of("hola", "chau")).isEmpty());
    }

    @Test
    @DisplayName("Lista de palabras vacía devuelve conjunto vacío")
    void listaVacia() throws IOException {
        var i = new IndiceInvertidoDisco(tempDir.resolve("idx.txt"));
        i.indexar("d1", "hola");
        assertTrue(i.buscarTodos(List.of()).isEmpty());
    }

    @Test
    @DisplayName("Rechaza docId en blanco")
    void rechazaDocIdBlanco() throws IOException {
        var i = new IndiceInvertidoDisco(tempDir.resolve("idx.txt"));
        assertThrows(IllegalArgumentException.class, () -> i.indexar(" ", "texto"));
    }
}
