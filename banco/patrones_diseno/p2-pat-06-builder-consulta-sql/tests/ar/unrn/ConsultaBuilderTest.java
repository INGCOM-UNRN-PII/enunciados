package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConsultaBuilderTest {
    @Test
    @DisplayName("Construye consulta completa con todas las cláusulas")
    void consultaCompleta() {
        ConsultaSql q = ConsultaSql.desde("usuarios")
                .seleccionar("id", "nombre")
                .donde("activo = true")
                .donde("edad >= 18")
                .ordenarPor("nombre")
                .limite(10)
                .construir();
        assertEquals("SELECT id, nombre FROM usuarios WHERE activo = true AND edad >= 18 ORDER BY nombre LIMIT 10", q.toSql());
    }

    @Test
    @DisplayName("Consulta mínima usa SELECT *")
    void consultaMinima() {
        ConsultaSql q = ConsultaSql.desde("productos").construir();
        assertEquals("SELECT * FROM productos", q.toSql());
    }

    @Test
    @DisplayName("Rechaza tabla vacía o límite no positivo")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> ConsultaSql.desde("  "));
        assertThrows(IllegalArgumentException.class, () -> ConsultaSql.desde("t").limite(0));
        assertThrows(IllegalArgumentException.class, () -> ConsultaSql.desde("t").donde(""));
    }

    @Test
    @DisplayName("Consulta construida es independiente de modificaciones posteriores al builder")
    void inmutabilidad() {
        ConsultaSql.Builder b = ConsultaSql.desde("items").seleccionar("id");
        ConsultaSql q1 = b.construir();
        b.donde("precio > 0");
        assertEquals("SELECT id FROM items", q1.toSql());
    }
}
