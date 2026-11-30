package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ProcesadorVentasCsvTest {
    @Test
    @DisplayName("Calcula total general de ventas CSV")
    void calculaTotal(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("ventas.csv");
        Files.writeString(csv, "producto,cantidad,precioUnitario\nLapiz,2,10.50\nCuaderno,1,100.00\n",
            StandardCharsets.UTF_8);
        assertEquals(121.0, ProcesadorVentasCsv.calcularTotal(csv), 1e-6);
    }

    @Test
    @DisplayName("Escribe resumen agrupado y ordenado alfabéticamente")
    void escribeResumen(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("ventas.csv");
        Path out = tempDir.resolve("resumen.txt");
        Files.writeString(csv, "producto,cantidad,precioUnitario\nLapiz,2,10.0\nAgenda,1,50.0\nLapiz,3,10.0\n",
            StandardCharsets.UTF_8);
        ProcesadorVentasCsv.escribirResumen(csv, out);
        assertEquals(List.of("Agenda: 50.00", "Lapiz: 50.00"), Files.readAllLines(out, StandardCharsets.UTF_8));
    }

    @Test
    @DisplayName("CSV solo con encabezado retorna total 0")
    void soloEncabezado(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("vacio.csv");
        Files.writeString(csv, "producto,cantidad,precioUnitario\n", StandardCharsets.UTF_8);
        assertEquals(0.0, ProcesadorVentasCsv.calcularTotal(csv), 1e-6);
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException ante fila mal formada")
    void filaInvalida(@TempDir Path tempDir) throws IOException {
        Path csv = tempDir.resolve("malo.csv");
        Files.writeString(csv, "producto,cantidad,precioUnitario\nLapiz,abc,10.0\n", StandardCharsets.UTF_8);
        assertThrows(IllegalArgumentException.class, () -> ProcesadorVentasCsv.calcularTotal(csv));
    }
}
