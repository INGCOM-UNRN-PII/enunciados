package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Comparator;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class OrdenadorGenericoTest {
    record Persona(String nombre, int edad) {}

    @Test
    @DisplayName("Encadena múltiples comparadores en orden")
    void encadenarComparadores() {
        Comparator<Persona> cmp = OrdenadorGenerico.encadenar(List.of(
                Comparator.comparingInt(Persona::edad),
                Comparator.comparing(Persona::nombre)
        ));
        List<Persona> entrada = List.of(
                new Persona("Zoe", 20),
                new Persona("Ana", 25),
                new Persona("Ana", 20)
        );
        List<Persona> res = OrdenadorGenerico.ordenar(entrada, cmp);
        assertEquals(List.of(new Persona("Ana", 20), new Persona("Zoe", 20), new Persona("Ana", 25)), res);
    }

    @Test
    @DisplayName("topN retorna los primeros n elementos o menos si no alcanza")
    void topN() {
        List<Integer> nums = List.of(5, 1, 4, 2, 3);
        assertEquals(List.of(1, 2, 3), OrdenadorGenerico.topN(nums, 3, Integer::compareTo));
        assertEquals(List.of(1, 2, 3, 4, 5), OrdenadorGenerico.topN(nums, 10, Integer::compareTo));
        assertEquals(List.of(), OrdenadorGenerico.topN(nums, 0, Integer::compareTo));
    }

    @Test
    @DisplayName("Ordenar no muta la colección original")
    void noMutaOriginal() {
        List<String> orig = List.of("c", "a", "b");
        List<String> ord = OrdenadorGenerico.ordenar(orig, String::compareTo);
        assertEquals(List.of("c", "a", "b"), orig);
        assertEquals(List.of("a", "b", "c"), ord);
    }

    @Test
    @DisplayName("Rechaza argumentos inválidos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> OrdenadorGenerico.encadenar(List.of()));
        assertThrows(IllegalArgumentException.class, () -> OrdenadorGenerico.topN(List.of(1), -1, Integer::compareTo));
        assertThrows(IllegalArgumentException.class, () -> OrdenadorGenerico.ordenar(null, Comparator.naturalOrder()));
    }
}
