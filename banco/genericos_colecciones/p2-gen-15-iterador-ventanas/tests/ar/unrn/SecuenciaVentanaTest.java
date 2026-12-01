package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class SecuenciaVentanaTest {
    @Test
    @DisplayName("Itera ventanas deslizantes de tamaño 3")
    void ventanasDeTres() {
        SecuenciaVentana<Integer> sec = new SecuenciaVentana<>(List.of(10, 20, 30, 40, 50), 3);
        List<List<Integer>> resultado = new ArrayList<>();
        for (List<Integer> v : sec) {
            resultado.add(v);
        }
        assertEquals(List.of(
                List.of(10, 20, 30),
                List.of(20, 30, 40),
                List.of(30, 40, 50)
        ), resultado);
    }

    @Test
    @DisplayName("Ventana mayor que la lista no produce elementos")
    void ventanaMayorQueLista() {
        SecuenciaVentana<String> sec = new SecuenciaVentana<>(List.of("a", "b"), 3);
        Iterator<List<String>> it = sec.iterator();
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    @DisplayName("Permite múltiples iteraciones independientes")
    void multiplesIteraciones() {
        SecuenciaVentana<Integer> sec = new SecuenciaVentana<>(List.of(1, 2, 3), 2);
        int count1 = 0;
        for (List<Integer> ignored : sec) count1++;
        int count2 = 0;
        for (List<Integer> ignored : sec) count2++;
        assertEquals(2, count1);
        assertEquals(2, count2);
    }

    @Test
    @DisplayName("Valida parámetros del constructor")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new SecuenciaVentana<>(null, 2));
        assertThrows(IllegalArgumentException.class, () -> new SecuenciaVentana<>(List.of(1, 2), 0));
    }
}
