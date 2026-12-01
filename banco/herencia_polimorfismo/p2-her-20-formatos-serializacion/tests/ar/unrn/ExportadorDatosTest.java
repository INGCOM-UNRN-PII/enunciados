package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class ExportadorDatosTest {
    @Test
    @DisplayName("Serializa en CSV ordenado alfabéticamente por clave")
    void csvOrdenado() {
        ExportadorDatos exp = new ExportadorDatos(new SerializadorCsv());
        String out = exp.exportarTodos(List.of(
                Map.of("nombre", "Ana", "edad", "30"),
                Map.of("nombre", "Luis", "edad", "25")
        ));
        assertEquals("30,Ana\n25,Luis", out);
    }

    @Test
    @DisplayName("Serializa en JSON simple determinístico")
    void jsonSimple() {
        SerializadorRegistro s = new SerializadorJsonSimple();
        assertEquals("{\"edad\":\"30\",\"nombre\":\"Ana\"}", s.serializar(Map.of("nombre", "Ana", "edad", "30")));
        assertEquals("{}", s.serializar(Map.of()));
    }

    @Test
    @DisplayName("Serializa en formato clave=valor")
    void keyValue() {
        SerializadorRegistro s = new SerializadorKeyValue();
        assertEquals("a=1\nb=2", s.serializar(Map.of("b", "2", "a", "1")));
    }

    @Test
    @DisplayName("Rechaza argumentos nulos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new ExportadorDatos(null));
        assertThrows(IllegalArgumentException.class, () -> new SerializadorCsv().serializar(null));
        assertThrows(IllegalArgumentException.class, () -> new ExportadorDatos(new SerializadorCsv()).exportarTodos(null));
    }
}
