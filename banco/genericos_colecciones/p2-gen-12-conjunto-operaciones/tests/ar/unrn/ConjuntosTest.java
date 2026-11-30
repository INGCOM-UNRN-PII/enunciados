package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ConjuntosTest {

    private final Set<Integer> a = Set.of(1, 2, 3);
    private final Set<Integer> b = Set.of(3, 4, 5);

    @Test
    @DisplayName("Calcula unión, intersección, diferencia y diferencia simétrica")
    void operacionesBasicas() {
        assertAll(
            () -> assertEquals(Set.of(1, 2, 3, 4, 5), Conjuntos.union(a, b)),
            () -> assertEquals(Set.of(3), Conjuntos.interseccion(a, b)),
            () -> assertEquals(Set.of(1, 2), Conjuntos.diferencia(a, b)),
            () -> assertEquals(Set.of(1, 2, 4, 5), Conjuntos.diferenciaSimetrica(a, b))
        );
    }

    @Test
    @DisplayName("No muta los conjuntos originales")
    void noMutaOriginales() {
        Conjuntos.union(a, b);
        Conjuntos.diferencia(a, b);
        assertEquals(Set.of(1, 2, 3), a);
        assertEquals(Set.of(3, 4, 5), b);
    }

    @Test
    @DisplayName("Devuelve conjuntos inmutables")
    void resultadoInmutable() {
        Set<Integer> u = Conjuntos.union(a, b);
        assertThrows(UnsupportedOperationException.class, () -> u.add(99));
    }

    @Test
    @DisplayName("Rechaza conjuntos nulos")
    void rechazaNulos() {
        assertThrows(NullPointerException.class, () -> Conjuntos.union(null, b));
    }
}
