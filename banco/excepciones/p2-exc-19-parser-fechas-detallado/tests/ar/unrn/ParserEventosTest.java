package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ParserEventosTest {

    @Test
    @DisplayName("Parsea una línea válida correctamente")
    void lineaValida() throws ParseoDetalladoException {
        ParserEventos parser = new ParserEventos();
        EventoSistema ev = parser.parsearLinea("2026-05-10;INFO;Inicio correcto", 1);

        assertEquals(LocalDate.of(2026, 5, 10), ev.fecha());
        assertEquals("INFO", ev.nivel());
        assertEquals("Inicio correcto", ev.mensaje());
    }

    @Test
    @DisplayName("Preserva causa DateTimeParseException y número de línea en fecha inválida")
    void fechaInvalida() {
        ParserEventos parser = new ParserEventos();
        ParseoDetalladoException ex = assertThrows(ParseoDetalladoException.class,
                () -> parser.parsearLinea("10-05-2026;ERROR;Algo falló", 4));

        assertEquals(4, ex.numeroLinea());
        assertEquals("fecha", ex.campo());
        assertInstanceOf(DateTimeParseException.class, ex.getCause());
    }

    @Test
    @DisplayName("parsearLote separa eventos válidos de errores detallados sin abortar")
    void loteMixto() {
        ParserEventos parser = new ParserEventos();
        ResultadoParseoEventos res = parser.parsearLote(List.of(
                "2026-01-01;INFO;Ok",
                "mal-formato",
                "2026-01-02;DEBUG;Nivel no soportado",
                "2026-01-03;WARN;  "
        ));

        assertEquals(1, res.eventos().size());
        assertEquals(3, res.errores().size());
        assertEquals("formato", res.errores().get(0).campo());
        assertEquals(2, res.errores().get(0).numeroLinea());
        assertEquals("nivel", res.errores().get(1).campo());
        assertEquals("mensaje", res.errores().get(2).campo());
    }

    @Test
    @DisplayName("parsearLote rechaza lista nula")
    void loteNulo() {
        ParserEventos parser = new ParserEventos();
        assertThrows(IllegalArgumentException.class, () -> parser.parsearLote(null));
    }
}
