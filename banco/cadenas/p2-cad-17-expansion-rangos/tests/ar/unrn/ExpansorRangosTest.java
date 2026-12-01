package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExpansorRangosTest {
    @Test
    @DisplayName("Expande rangos y números individuales")
    void expande() {
        assertArrayEquals(new int[]{1, 2, 3, 5, 7, 8, 9}, ExpansorRangos.expandir("1-3, 5, 7-9"));
        assertArrayEquals(new int[]{-2, -1, 0}, ExpansorRangos.expandir("-2-0"));
    }

    @Test
    @DisplayName("Compacta secuencias crecientes")
    void compacta() {
        assertEquals("1-3,5,7-8", ExpansorRangos.compactar(new int[]{1, 2, 3, 5, 7, 8}));
        assertEquals("", ExpansorRangos.compactar(new int[0]));
    }

    @Test
    @DisplayName("Rechaza rangos invertidos o sintaxis inválida")
    void expandirInvalido() {
        assertThrows(IllegalArgumentException.class, () -> ExpansorRangos.expandir("5-2"));
        assertThrows(IllegalArgumentException.class, () -> ExpansorRangos.expandir("1,,3"));
        assertThrows(IllegalArgumentException.class, () -> ExpansorRangos.expandir(""));
    }

    @Test
    @DisplayName("Compactar rechaza arreglos no estrictamente crecientes")
    void compactarInvalido() {
        assertThrows(IllegalArgumentException.class, () -> ExpansorRangos.compactar(new int[]{1, 1, 2}));
        assertThrows(IllegalArgumentException.class, () -> ExpansorRangos.compactar(null));
    }
}
