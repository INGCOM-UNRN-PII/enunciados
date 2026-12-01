package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ParserDiccionarioTest {

    @Test
    @DisplayName("Parsea diccionario válido y diccionario vacío")
    void diccionarioValido() throws SintaxisException {
        ParserDiccionario p = new ParserDiccionario();
        assertEquals(Map.of(), p.parsear(" { } "));
        assertEquals(Map.of("host", "localhost", "puerto", "8080"),
                p.parsear("{ host = localhost , puerto = 8080 }"));
    }

    @Test
    @DisplayName("Reporta posición exacta cuando faltan llaves")
    void faltanLlaves() {
        ParserDiccionario p = new ParserDiccionario();
        SintaxisException e1 = assertThrows(SintaxisException.class, () -> p.parsear("  a=1}"));
        assertEquals(2, e1.posicion());

        SintaxisException e2 = assertThrows(SintaxisException.class, () -> p.parsear("{a=1"));
        assertEquals(3, e2.posicion());
    }

    @Test
    @DisplayName("Reporta posición del par inválido o clave duplicada")
    void parInvalidoODuplicado() {
        ParserDiccionario p = new ParserDiccionario();
        SintaxisException e1 = assertThrows(SintaxisException.class, () -> p.parsear("{a=1, sinigual}"));
        assertTrue(e1.posicion() >= 5);

        SintaxisException e2 = assertThrows(SintaxisException.class, () -> p.parsear("{a=1, a=2}"));
        assertTrue(e2.posicion() >= 5);
    }

    @Test
    @DisplayName("Rechaza texto nulo o vacío en posición 0")
    void textoNuloOVacio() {
        ParserDiccionario p = new ParserDiccionario();
        SintaxisException ex = assertThrows(SintaxisException.class, () -> p.parsear("   "));
        assertEquals(0, ex.posicion());
    }
}
