package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GeneradorCuotasTest {

    @Test
    @DisplayName("División exacta genera cuotas idénticas")
    void divisionExacta() {
        assertIterableEquals(List.of(1000L, 1000L, 1000L), GeneradorCuotas.generar(3000L, 3));
    }

    @Test
    @DisplayName("El resto se suma únicamente en la última cuota")
    void restoEnUltimaCuota() {
        List<Long> cuotas = GeneradorCuotas.generar(1000L, 3);
        assertIterableEquals(List.of(333L, 333L, 334L), cuotas);
        assertEquals(1000L, cuotas.stream().mapToLong(Long::longValue).sum());
    }

    @Test
    @DisplayName("Una sola cuota devuelve el total íntegro")
    void unaSolaCuota() {
        assertIterableEquals(List.of(555L), GeneradorCuotas.generar(555L, 1));
    }

    @Test
    @DisplayName("Rechaza montos o cantidad de cuotas inválidas")
    void rechazaInvalidos() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> GeneradorCuotas.generar(0L, 3)),
            () -> assertThrows(IllegalArgumentException.class, () -> GeneradorCuotas.generar(100L, 0))
        );
    }
}
