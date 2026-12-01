package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SegmentTreeMinTest {

    @Test
    @DisplayName("Responde mínimos en subrangos y rango completo")
    void minimoEnRangos() {
        SegmentTreeMin st = new SegmentTreeMin(new int[]{5, 2, 8, -1, 4, 7});
        assertEquals(-1, st.minimoEnRango(0, 5));
        assertEquals(2, st.minimoEnRango(0, 2));
        assertEquals(4, st.minimoEnRango(4, 5));
    }

    @Test
    @DisplayName("Actualiza un elemento y refleja el nuevo mínimo")
    void actualizarElemento() {
        SegmentTreeMin st = new SegmentTreeMin(new int[]{5, 2, 8, 3});
        assertEquals(2, st.minimoEnRango(0, 3));
        st.actualizar(1, 10);
        assertEquals(3, st.minimoEnRango(0, 3));
        st.actualizar(2, -5);
        assertEquals(-5, st.minimoEnRango(1, 3));
    }

    @Test
    @DisplayName("Funciona con arreglo de un solo elemento")
    void unSoloElemento() {
        SegmentTreeMin st = new SegmentTreeMin(new int[]{42});
        assertEquals(42, st.minimoEnRango(0, 0));
        st.actualizar(0, 7);
        assertEquals(7, st.minimoEnRango(0, 0));
    }

    @Test
    @DisplayName("Valida parámetros de entrada y rangos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new SegmentTreeMin(null));
        assertThrows(IllegalArgumentException.class, () -> new SegmentTreeMin(new int[0]));
        SegmentTreeMin st = new SegmentTreeMin(new int[]{1, 2, 3});
        assertThrows(IllegalArgumentException.class, () -> st.actualizar(3, 0));
        assertThrows(IllegalArgumentException.class, () -> st.minimoEnRango(2, 1));
    }
}
