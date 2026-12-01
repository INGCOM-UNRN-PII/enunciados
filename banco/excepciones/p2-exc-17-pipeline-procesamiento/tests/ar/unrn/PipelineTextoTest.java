package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PipelineTextoTest {

    private static EtapaTexto etapa(String nombre, java.util.function.Function<String, String> fn) {
        return new EtapaTexto() {
            @Override
            public String nombre() {
                return nombre;
            }

            @Override
            public String aplicar(String entrada) {
                return fn.apply(entrada);
            }
        };
    }

    @Test
    @DisplayName("Ejecuta todas las etapas en orden en modo estricto")
    void estrictoExitoso() throws PipelineException {
        PipelineTexto p = new PipelineTexto(List.of(
                etapa("trim", String::trim),
                etapa("upper", String::toUpperCase)
        ));
        assertEquals("HOLA", p.ejecutarEstricto("  hola  "));
    }

    @Test
    @DisplayName("Modo estricto envuelve excepción con nombre e índice de etapa")
    void estrictoFallaConContexto() {
        PipelineTexto p = new PipelineTexto(List.of(
                etapa("trim", String::trim),
                etapa("parseInt", s -> {
                    Integer.parseInt(s);
                    return s;
                }),
                etapa("upper", String::toUpperCase)
        ));

        PipelineException ex = assertThrows(PipelineException.class, () -> p.ejecutarEstricto("abc"));
        assertEquals("parseInt", ex.etapa());
        assertEquals(1, ex.indiceEtapa());
        assertInstanceOf(NumberFormatException.class, ex.getCause());
    }

    @Test
    @DisplayName("Modo tolerante continúa con el valor previo y acumula errores")
    void toleranteContinua() {
        PipelineTexto p = new PipelineTexto(List.of(
                etapa("trim", String::trim),
                etapa("bomba", s -> {
                    throw new IllegalStateException("fallo");
                }),
                etapa("upper", String::toUpperCase)
        ));

        ResultadoPipeline res = p.ejecutarTolerante("  hola  ");
        assertEquals("HOLA", res.valorFinal());
        assertEquals(1, res.errores().size());
        assertTrue(res.errores().get(0).contains("bomba"));
    }

    @Test
    @DisplayName("Valida precondiciones de constructor y entrada")
    void precondiciones() {
        assertThrows(IllegalArgumentException.class, () -> new PipelineTexto(null));
        PipelineTexto p = new PipelineTexto(List.of());
        assertThrows(IllegalArgumentException.class, () -> p.ejecutarEstricto(null));
    }
}
