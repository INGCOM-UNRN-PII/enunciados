package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CatalogoTest {

    private Catalogo catalogo;
    private Producto p1, p2, p3;

    @BeforeEach
    void setUp() {
        catalogo = new Catalogo();
        p1 = new Producto("C", "Zapatilla", 5000);
        p2 = new Producto("A", "Buzo", 5000);
        p3 = new Producto("B", "Media", 1000);
        catalogo.agregar(p1);
        catalogo.agregar(p2);
        catalogo.agregar(p3);
    }

    @Test
    @DisplayName("Orden natural ordena por código ascendente")
    void ordenPorCodigo() {
        assertIterableEquals(List.of(p2, p3, p1), catalogo.ordenadosPorCodigo());
    }

    @Test
    @DisplayName("Ordena por precio ascendente y desempata por nombre")
    void ordenPorPrecioYNombre() {
        assertIterableEquals(List.of(p3, p2, p1), catalogo.ordenadosPorPrecioAscLuegoNombre());
    }

    @Test
    @DisplayName("Catálogo vacío devuelve listas vacías")
    void catalogoVacio() {
        Catalogo vacio = new Catalogo();
        assertTrue(vacio.ordenadosPorCodigo().isEmpty());
        assertTrue(vacio.ordenadosPorPrecioAscLuegoNombre().isEmpty());
    }

    @Test
    @DisplayName("Rechaza productos inválidos o nulos")
    void rechazaInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new Producto("", "X", 10));
        assertThrows(NullPointerException.class, () -> catalogo.agregar(null));
    }
}
