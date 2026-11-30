package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CsvCodecTest {
    private final CsvCodec codec = new CsvCodec();

    @Test
    @DisplayName("Formatea y parsea campos con comas y comillas dobles")
    void roundTripEscapado() {
        List<String> fila = List.of("Gómez, Ana", "Dice \"Hola\"", "Simple", "");
        String linea = codec.formatearFila(fila);
        assertEquals("\"Gómez, Ana\",\"Dice \"\"Hola\"\"\",Simple,", linea);
        assertEquals(fila, codec.parsearFila(linea));
    }

    @Test
    @DisplayName("Escribe y lee tabla completa en archivo")
    void tablaEnArchivo(@TempDir Path tempDir) {
        Path csv = tempDir.resolve("datos.csv");
        List<List<String>> tabla = List.of(
                List.of("producto", "descripcion"),
                List.of("Monitor 24\"", "Full HD, IPS")
        );
        codec.escribirTabla(csv, tabla);
        assertEquals(tabla, codec.leerTabla(csv));
    }

    @Test
    @DisplayName("Archivo inexistente retorna tabla vacía")
    void archivoInexistente(@TempDir Path tempDir) {
        assertTrue(codec.leerTabla(tempDir.resolve("faltante.csv")).isEmpty());
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException ante comillas sin cerrar o mal ubicadas")
    void comillasInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> codec.parsearFila("\"sin cerrar,algo"));
        assertThrows(IllegalArgumentException.class, () -> codec.parsearFila("ab\"cd,ef"));
    }
}
