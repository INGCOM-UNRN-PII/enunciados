package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ImportadorMovimientosTest {

    @Test
    @DisplayName("Importa filas válidas y reporta filas corruptas sin abortar el lote")
    void importaConErroresParciales(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("movs.txt");
        Files.writeString(csv,
                "2026-03-01;Sueldo;250000.00\n"
                + "fecha-mala;Alquiler;-50000\n"
                + "2026-03-02;;-1200\n"
                + "2026-03-03;Supermercado;abc\n"
                + "2026-03-04;Café;-1500.50\n");

        ImportadorMovimientos imp = new ImportadorMovimientos();
        ResultadoImportacion res = imp.importar(csv);

        assertEquals(2, res.validos().size());
        assertEquals(new Movimiento(LocalDate.of(2026, 3, 1), "Sueldo", 250000.00), res.validos().get(0));
        assertEquals(3, res.errores().size());
        assertEquals(2, res.errores().get(0).numeroLinea());
        assertEquals(3, res.errores().get(1).numeroLinea());
        assertEquals(4, res.errores().get(2).numeroLinea());
    }

    @Test
    @DisplayName("Ignora líneas en blanco correctamente")
    void ignoraLineasEnBlanco(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("blancos.txt");
        Files.writeString(csv, "\n2026-01-01;Pago;100\n\n");
        ResultadoImportacion res = new ImportadorMovimientos().importar(csv);
        assertEquals(1, res.validos().size());
        assertTrue(res.errores().isEmpty());
    }

    @Test
    @DisplayName("Archivo inexistente retorna resultado vacío")
    void archivoInexistente(@TempDir Path tempDir) {
        ResultadoImportacion res = new ImportadorMovimientos().importar(tempDir.resolve("no.txt"));
        assertTrue(res.validos().isEmpty());
        assertTrue(res.errores().isEmpty());
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException si archivo es null")
    void archivoNulo() {
        assertThrows(IllegalArgumentException.class, () -> new ImportadorMovimientos().importar(null));
    }
}
