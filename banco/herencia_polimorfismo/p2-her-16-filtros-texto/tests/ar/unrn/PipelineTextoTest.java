package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PipelineTextoTest {
    @Test
    @DisplayName("Pipeline aplica filtros en orden secuencial")
    void pipelineCompleto() {
        PipelineTexto pipe = new PipelineTexto(List.of(
                new EliminarDigitos(),
                new RecortarEspacios(),
                new ReemplazarTexto("hola", "chau"),
                new AMayusculas()
        ));
        assertEquals("CHAU MUNDO", pipe.procesar("  hola123   mundo45  "));
    }

    @Test
    @DisplayName("Pipeline sin filtros retorna el texto intacto")
    void pipelineVacio() {
        PipelineTexto pipe = new PipelineTexto(List.of());
        assertEquals("abc", pipe.procesar("abc"));
    }

    @Test
    @DisplayName("El orden de los filtros altera el resultado")
    void ordenImporta() {
        PipelineTexto p1 = new PipelineTexto(List.of(new AMayusculas(), new ReemplazarTexto("A", "X")));
        PipelineTexto p2 = new PipelineTexto(List.of(new ReemplazarTexto("A", "X"), new AMayusculas()));
        assertEquals("X", p1.procesar("a"));
        assertEquals("A", p2.procesar("a"));
    }

    @Test
    @DisplayName("Rechaza entradas y configuraciones nulas")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new ReemplazarTexto("", "x"));
        assertThrows(IllegalArgumentException.class, () -> new PipelineTexto(null));
        PipelineTexto pipe = new PipelineTexto(List.of(new AMayusculas()));
        assertThrows(IllegalArgumentException.class, () -> pipe.procesar(null));
    }
}
