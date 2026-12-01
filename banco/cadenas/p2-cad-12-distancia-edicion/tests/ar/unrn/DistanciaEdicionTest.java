package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DistanciaEdicionTest {
    @Test
    @DisplayName("Calcula distancia de Hamming")
    void hamming() {
        assertEquals(3, DistanciaEdicion.distanciaHamming("karolin", "kathrin"));
        assertEquals(0, DistanciaEdicion.distanciaHamming("", ""));
    }

    @Test
    @DisplayName("Calcula distancia de Levenshtein")
    void levenshtein() {
        assertEquals(3, DistanciaEdicion.distanciaLevenshtein("kitten", "sitting"));
        assertEquals(4, DistanciaEdicion.distanciaLevenshtein("", "java"));
        assertEquals(0, DistanciaEdicion.distanciaLevenshtein("unrn", "unrn"));
    }

    @Test
    @DisplayName("Hamming rechaza longitudes distintas")
    void hammingDistintaLongitud() {
        assertThrows(IllegalArgumentException.class, () -> DistanciaEdicion.distanciaHamming("abc", "ab"));
    }

    @Test
    @DisplayName("Rechaza cadenas nulas")
    void nulas() {
        assertThrows(IllegalArgumentException.class, () -> DistanciaEdicion.distanciaHamming(null, "a"));
        assertThrows(IllegalArgumentException.class, () -> DistanciaEdicion.distanciaLevenshtein("a", null));
    }
}
