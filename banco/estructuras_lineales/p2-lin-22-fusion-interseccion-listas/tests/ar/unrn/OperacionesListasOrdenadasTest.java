package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class OperacionesListasOrdenadasTest {

    @Test
    @DisplayName("Fusiona listas ordenadas eliminando duplicados")
    void fusionSinDuplicados() {
        List<Integer> a = List.of(1, 2, 2, 5, 8);
        List<Integer> b = List.of(2, 3, 5, 9);
        assertEquals(List.of(1, 2, 3, 5, 8, 9), OperacionesListasOrdenadas.fusionarSinDuplicados(a, b));
    }

    @Test
    @DisplayName("Calcula intersección sin duplicados")
    void interseccionSinDuplicados() {
        List<Integer> a = List.of(1, 2, 2, 4, 5);
        List<Integer> b = List.of(2, 2, 3, 5, 6);
        assertEquals(List.of(2, 5), OperacionesListasOrdenadas.interseccion(a, b));
    }

    @Test
    @DisplayName("Maneja listas vacías correctamente")
    void listasVacias() {
        assertEquals(List.of(1, 2), OperacionesListasOrdenadas.fusionarSinDuplicados(List.of(), List.of(1, 2)));
        assertEquals(List.of(), OperacionesListasOrdenadas.interseccion(List.of(), List.of(1, 2)));
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException si alguna lista es null")
    void listasNulas() {
        assertThrows(IllegalArgumentException.class, () -> OperacionesListasOrdenadas.fusionarSinDuplicados(null, List.<Integer>of()));
        assertThrows(IllegalArgumentException.class, () -> OperacionesListasOrdenadas.interseccion(List.<Integer>of(), null));
    }
}
