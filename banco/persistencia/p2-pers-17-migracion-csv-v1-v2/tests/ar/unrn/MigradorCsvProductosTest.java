package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MigradorCsvProductosTest {
    @TempDir Path tempDir;

    @Test
    @DisplayName("Migra CSV v1 a v2 agregando moneda y activo")
    void migraCorrectamente() throws IOException {
        Path v1 = tempDir.resolve("v1.csv");
        Path v2 = tempDir.resolve("v2.csv");
        Files.write(v1, List.of("id,nombre,precio", "1,Mouse,15.5", "2,Teclado,30.0"));

        var res = new MigradorCsvProductos().migrar(v1, v2, "ARS");
        assertEquals(new ResultadoMigracion(2, 0), res);
        List<String> out = Files.readAllLines(v2);
        assertEquals(List.of("id,nombre,precio,moneda,activo", "1,Mouse,15.5,ARS,true", "2,Teclado,30.0,ARS,true"), out);
    }

    @Test
    @DisplayName("Omite filas malformadas o con precio negativo")
    void omiteFilasInvalidas() throws IOException {
        Path v1 = tempDir.resolve("v1.csv");
        Path v2 = tempDir.resolve("v2.csv");
        Files.write(v1, List.of("id,nombre,precio", "1,Ok,10", "2,Malo,-5", "3,Incompleto", "4,NoNum,abc"));

        var res = new MigradorCsvProductos().migrar(v1, v2, "USD");
        assertEquals(new ResultadoMigracion(1, 3), res);
    }

    @Test
    @DisplayName("Falla si archivo origen no existe")
    void origenInexistente() {
        assertThrows(IllegalArgumentException.class,
                () -> new MigradorCsvProductos().migrar(tempDir.resolve("no.csv"), tempDir.resolve("v2.csv"), "ARS"));
    }

    @Test
    @DisplayName("Falla si moneda por defecto está en blanco")
    void monedaInvalida() throws IOException {
        Path v1 = tempDir.resolve("v1.csv");
        Files.writeString(v1, "id,nombre,precio\n");
        assertThrows(IllegalArgumentException.class,
                () -> new MigradorCsvProductos().migrar(v1, tempDir.resolve("v2.csv"), " "));
    }
}
