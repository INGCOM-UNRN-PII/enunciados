package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BufferMetricasTest {

    @Test
    @DisplayName("Calcula promedio, mínimo y máximo antes de llenarse")
    void estadisticasBasicas() {
        BufferMetricas bm = new BufferMetricas(4);
        bm.registrar(10.0);
        bm.registrar(20.0);
        bm.registrar(30.0);

        assertEquals(3, bm.cantidadActual());
        assertEquals(20.0, bm.promedio(), 1e-9);
        assertEquals(10.0, bm.minimo(), 1e-9);
        assertEquals(30.0, bm.maximo(), 1e-9);
        assertEquals(List.of(10.0, 20.0, 30.0), bm.ultimasMuestras());
    }

    @Test
    @DisplayName("Sobrescribe muestras antiguas manteniendo orden cronológico")
    void sobrescribeAntiguas() {
        BufferMetricas bm = new BufferMetricas(3);
        bm.registrar(1.0);
        bm.registrar(2.0);
        bm.registrar(3.0);
        bm.registrar(4.0);
        bm.registrar(5.0);

        assertEquals(3, bm.cantidadActual());
        assertEquals(List.of(3.0, 4.0, 5.0), bm.ultimasMuestras());
        assertEquals(4.0, bm.promedio(), 1e-9);
        assertEquals(3.0, bm.minimo(), 1e-9);
        assertEquals(5.0, bm.maximo(), 1e-9);
    }

    @Test
    @DisplayName("Lanza excepciones cuando está vacío")
    void bufferVacio() {
        BufferMetricas bm = new BufferMetricas(2);
        assertTrue(bm.ultimasMuestras().isEmpty());
        assertThrows(IllegalStateException.class, bm::promedio);
        assertThrows(IllegalStateException.class, bm::minimo);
        assertThrows(IllegalStateException.class, bm::maximo);
    }

    @Test
    @DisplayName("Valida capacidad y valores no finitos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new BufferMetricas(0));
        BufferMetricas bm = new BufferMetricas(2);
        assertThrows(IllegalArgumentException.class, () -> bm.registrar(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> bm.registrar(Double.POSITIVE_INFINITY));
    }
}
