package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class TemplateMethodTest {
    @Test
    @DisplayName("Importa productos ignorando líneas en blanco")
    void importaProductos() {
        ImportadorProductos imp = new ImportadorProductos();
        List<ProductoImportado> res = imp.importar(List.of("Lapiz;120.5", "  ", "Goma;50"));
        assertEquals(2, res.size());
        assertEquals("Lapiz", res.get(0).nombre());
        assertEquals(50.0, res.get(1).precio(), 0.001);
    }

    @Test
    @DisplayName("Importa enteros positivos")
    void importaEnteros() {
        ImportadorEnterosPositivos imp = new ImportadorEnterosPositivos();
        assertEquals(List.of(10, 25), imp.importar(List.of("10", " 25 ")));
    }

    @Test
    @DisplayName("Lanza excepción ante línea con formato inválido")
    void lineaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> new ImportadorProductos().importar(List.of("SinPuntoYComa")));
        assertThrows(IllegalArgumentException.class, () -> new ImportadorEnterosPositivos().importar(List.of("-5")));
    }

    @Test
    @DisplayName("Lista nula lanza IllegalArgumentException")
    void listaNula() {
        assertThrows(IllegalArgumentException.class, () -> new ImportadorEnterosPositivos().importar(null));
    }
}
