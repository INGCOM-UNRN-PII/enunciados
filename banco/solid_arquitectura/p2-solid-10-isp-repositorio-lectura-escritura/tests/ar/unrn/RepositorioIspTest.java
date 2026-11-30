package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class RepositorioIspTest {
    @Test
    @DisplayName("ServicioCatalogo solo requiere LectorProductos")
    void catalogoSoloLectura() {
        LectorProductos lectorFijo = new LectorProductos() {
            public java.util.Optional<Producto> buscarPorCodigo(String c) { return java.util.Optional.empty(); }
            public List<Producto> listarTodos() {
                return List.of(new Producto("P1", "Lapiz", 10, 5), new Producto("P2", "Goma", 5, 0));
            }
        };
        ServicioCatalogo cat = new ServicioCatalogo(lectorFijo);
        assertEquals(1, cat.disponiblesConStock().size());
        assertEquals(50.0, cat.valorTotalInventario(), 0.001);
    }

    @Test
    @DisplayName("ServicioInventario repone stock y actualiza repositorio")
    void reponeStock() {
        RepositorioProductosMemoria repo = new RepositorioProductosMemoria();
        repo.guardar(new Producto("P1", "Lapiz", 10, 2));
        new ServicioInventario(repo, repo).reponerStock("P1", 8);
        assertEquals(10, repo.buscarPorCodigo("P1").orElseThrow().stock());
    }

    @Test
    @DisplayName("Eliminar producto existente retorna true y ausente false")
    void eliminarProducto() {
        RepositorioProductosMemoria repo = new RepositorioProductosMemoria();
        repo.guardar(new Producto("P1", "Lapiz", 10, 2));
        assertTrue(repo.eliminar("P1"));
        assertFalse(repo.eliminar("P1"));
    }

    @Test
    @DisplayName("Reponer stock de producto inexistente lanza IllegalStateException")
    void reponerInexistente() {
        RepositorioProductosMemoria repo = new RepositorioProductosMemoria();
        ServicioInventario inv = new ServicioInventario(repo, repo);
        assertThrows(IllegalStateException.class, () -> inv.reponerStock("NO", 5));
    }
}
