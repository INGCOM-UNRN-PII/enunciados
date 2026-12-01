package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PipelineEtlTest {
    @Test
    @DisplayName("Ejecuta ETL filtrando nulos como descartados")
    void ejecutaEtlConDescartes() {
        List<Integer> destino = new ArrayList<>();
        var pipeline = new PipelineEtl<String, Integer>(
                () -> List.of("10", "invalido", "25"),
                s -> s.matches("\\d+") ? Integer.parseInt(s) : null,
                destino::addAll
        );
        ResultadoEtl res = pipeline.ejecutar();
        assertEquals(new ResultadoEtl(3, 2, 1), res);
        assertEquals(List.of(10, 25), destino);
    }

    @Test
    @DisplayName("Maneja origen vacío correctamente")
    void origenVacio() {
        List<String> destino = new ArrayList<>();
        var pipeline = new PipelineEtl<String, String>(List::of, String::toUpperCase, destino::addAll);
        ResultadoEtl res = pipeline.ejecutar();
        assertEquals(new ResultadoEtl(0, 0, 0), res);
        assertTrue(destino.isEmpty());
    }

    @Test
    @DisplayName("Todos los elementos descartados carga lista vacía")
    void todosDescartados() {
        List<String> destino = new ArrayList<>();
        var pipeline = new PipelineEtl<String, String>(() -> List.of("a", "b"), s -> null, destino::addAll);
        ResultadoEtl res = pipeline.ejecutar();
        assertEquals(new ResultadoEtl(2, 0, 2), res);
        assertTrue(destino.isEmpty());
    }

    @Test
    @DisplayName("Rechaza dependencias nulas en constructor")
    void rechazaNulos() {
        assertThrows(NullPointerException.class, () -> new PipelineEtl<String, String>(null, s -> s, l -> {}));
    }
}
