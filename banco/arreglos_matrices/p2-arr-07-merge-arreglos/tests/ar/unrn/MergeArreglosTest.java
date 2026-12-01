package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MergeArreglosTest {
    @Test
    @DisplayName("Combina dos arreglos ordenados conservando duplicados")
    void combinaConDuplicados() {
        assertArrayEquals(
            new int[]{1, 2, 2, 3, 4, 5},
            MergeArreglos.combinarOrdenados(new int[]{1, 2, 4}, new int[]{2, 3, 5})
        );
    }

    @Test
    @DisplayName("Combina dos arreglos ordenados eliminando duplicados")
    void combinaSinDuplicados() {
        assertArrayEquals(
            new int[]{1, 2, 3, 4, 5},
            MergeArreglos.combinarSinDuplicados(new int[]{1, 2, 2, 4}, new int[]{2, 3, 5, 5})
        );
    }

    @Test
    @DisplayName("Maneja arreglos vacíos")
    void vacios() {
        assertArrayEquals(new int[]{1, 2}, MergeArreglos.combinarOrdenados(new int[0], new int[]{1, 2}));
        assertArrayEquals(new int[0], MergeArreglos.combinarSinDuplicados(new int[0], new int[0]));
    }

    @Test
    @DisplayName("Rechaza arreglos nulos o desordenados")
    void invalidos() {
        assertThrows(IllegalArgumentException.class, () -> MergeArreglos.combinarOrdenados(null, new int[]{1}));
        assertThrows(IllegalArgumentException.class, () -> MergeArreglos.combinarSinDuplicados(new int[]{3, 1}, new int[]{2}));
    }
}
