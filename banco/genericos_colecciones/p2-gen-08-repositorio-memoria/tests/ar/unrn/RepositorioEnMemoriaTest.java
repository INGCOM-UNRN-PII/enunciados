package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class RepositorioEnMemoriaTest {

    record Alumno(Integer id, String nombre) implements Identificable<Integer> {}

    @Test
    @DisplayName("Guarda, busca y actualiza por ID")
    void guardaYBusca() {
        Repositorio<Integer, Alumno> repo = new RepositorioEnMemoria<>();
        repo.guardar(new Alumno(1, "Ana"));
        assertEquals(Optional.of(new Alumno(1, "Ana")), repo.buscarPorId(1));

        repo.guardar(new Alumno(1, "Ana María"));
        assertEquals(1, repo.listarTodos().size());
        assertEquals("Ana María", repo.buscarPorId(1).orElseThrow().nombre());
    }

    @Test
    @DisplayName("Elimina entidad existente y devuelve false si no existe")
    void elimina() {
        Repositorio<Integer, Alumno> repo = new RepositorioEnMemoria<>();
        repo.guardar(new Alumno(1, "Ana"));
        assertTrue(repo.eliminar(1));
        assertFalse(repo.eliminar(1));
        assertTrue(repo.buscarPorId(1).isEmpty());
    }

    @Test
    @DisplayName("listarTodos devuelve lista inmutable")
    void listarInmutable() {
        Repositorio<Integer, Alumno> repo = new RepositorioEnMemoria<>();
        repo.guardar(new Alumno(1, "Ana"));
        assertThrows(UnsupportedOperationException.class, () -> repo.listarTodos().add(new Alumno(2, "Beto")));
    }

    @Test
    @DisplayName("Rechaza entidad o ID nulo")
    void rechazaNulos() {
        Repositorio<Integer, Alumno> repo = new RepositorioEnMemoria<>();
        assertThrows(NullPointerException.class, () -> repo.guardar(null));
        assertThrows(NullPointerException.class, () -> repo.guardar(new Alumno(null, "Ana")));
    }
}
