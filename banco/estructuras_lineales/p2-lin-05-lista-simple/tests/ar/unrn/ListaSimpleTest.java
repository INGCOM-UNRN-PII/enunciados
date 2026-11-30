package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ListaSimpleTest {

    @Test
    @DisplayName("Agrega al inicio, al final e inserta en posición intermedia")
    void inserciones() {
        ListaSimple<String> lista = new ListaSimple<>();
        lista.agregarAlFinal("B");
        lista.agregarAlInicio("A");
        lista.agregarAlFinal("D");
        lista.insertarEn(2, "C");

        assertEquals(List.of("A", "B", "C", "D"), lista.aListaJava());
        assertEquals(4, lista.tamanio());
    }

    @Test
    @DisplayName("Obtiene y verifica pertenencia de elementos")
    void obtenerYContiene() {
        ListaSimple<Integer> lista = new ListaSimple<>();
        lista.agregarAlFinal(10);
        lista.agregarAlFinal(20);
        lista.agregarAlFinal(30);

        assertEquals(20, lista.obtener(1));
        assertTrue(lista.contiene(30));
        assertFalse(lista.contiene(99));
    }

    @Test
    @DisplayName("Elimina en cabeza, medio y cola correctamente")
    void eliminar() {
        ListaSimple<String> lista = new ListaSimple<>();
        lista.agregarAlFinal("A");
        lista.agregarAlFinal("B");
        lista.agregarAlFinal("C");
        lista.agregarAlFinal("D");

        assertEquals("B", lista.eliminarEn(1));
        assertEquals("A", lista.eliminarEn(0));
        assertEquals("D", lista.eliminarEn(1));
        assertEquals(List.of("C"), lista.aListaJava());
    }

    @Test
    @DisplayName("Lanza excepciones por índice fuera de rango o elemento nulo")
    void excepciones() {
        ListaSimple<String> lista = new ListaSimple<>();
        assertThrows(IllegalArgumentException.class, () -> lista.agregarAlInicio(null));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.obtener(0));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.eliminarEn(0));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.insertarEn(1, "X"));
    }
}
