package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PaginadorTest {
    @Test
    @DisplayName("Pagina correctamente con última página parcial")
    void paginacionParcial() {
        Paginador<Integer> pag = new Paginador<>(List.of(1, 2, 3, 4, 5), 2);
        assertEquals(3, pag.totalPaginas());

        Pagina<Integer> p0 = pag.obtenerPagina(0);
        assertEquals(List.of(1, 2), p0.contenido());
        assertFalse(p0.tieneAnterior());
        assertTrue(p0.tieneSiguiente());

        Pagina<Integer> p2 = pag.obtenerPagina(2);
        assertEquals(List.of(5), p2.contenido());
        assertTrue(p2.tieneAnterior());
        assertFalse(p2.tieneSiguiente());
    }

    @Test
    @DisplayName("Lista vacía permite página 0 vacía")
    void listaVacia() {
        Paginador<String> pag = new Paginador<>(List.of(), 5);
        assertEquals(0, pag.totalPaginas());
        Pagina<String> p0 = pag.obtenerPagina(0);
        assertTrue(p0.contenido().isEmpty());
        assertFalse(p0.tieneSiguiente());
    }

    @Test
    @DisplayName("Rechaza páginas fuera de rango")
    void fueraDeRango() {
        Paginador<Integer> pag = new Paginador<>(List.of(1, 2, 3), 2);
        assertThrows(IllegalArgumentException.class, () -> pag.obtenerPagina(-1));
        assertThrows(IllegalArgumentException.class, () -> pag.obtenerPagina(2));
    }

    @Test
    @DisplayName("Valida constructor")
    void validaConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Paginador<>(null, 2));
        assertThrows(IllegalArgumentException.class, () -> new Paginador<>(List.of(1), 0));
    }
}
