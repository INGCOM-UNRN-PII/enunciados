package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class HistorialChecksumTest {
    @TempDir Path tempDir;

    @Test
    @DisplayName("Registra y lee transacciones válidas verificando CRC32")
    void registraYLee() throws IOException {
        Path f = tempDir.resolve("tx.log");
        var hist = new HistorialTransaccionesChecksum(f);
        var t1 = new TransaccionRegistrada("T1", "CTA-1", 150.5);
        var t2 = new TransaccionRegistrada("T2", "CTA-2", 99.0);
        hist.registrar(t1);
        hist.registrar(t2);
        assertEquals(List.of(t1, t2), hist.leerTodas());
    }

    @Test
    @DisplayName("Detecta manipulación de monto en archivo mediante CorrupcionDatosException")
    void detectaManipulacion() throws IOException {
        Path f = tempDir.resolve("tx.log");
        var hist = new HistorialTransaccionesChecksum(f);
        hist.registrar(new TransaccionRegistrada("T1", "CTA-1", 100.0));
        String alterado = Files.readString(f).replace("100.0", "9999.0");
        Files.writeString(f, alterado);
        assertThrows(CorrupcionDatosException.class, hist::leerTodas);
    }

    @Test
    @DisplayName("Archivo inexistente devuelve lista vacía")
    void archivoInexistente() throws IOException {
        var hist = new HistorialTransaccionesChecksum(tempDir.resolve("no.log"));
        assertTrue(hist.leerTodas().isEmpty());
    }

    @Test
    @DisplayName("Rechaza transacción con ID en blanco")
    void validaId() {
        var hist = new HistorialTransaccionesChecksum(tempDir.resolve("tx.log"));
        assertThrows(IllegalArgumentException.class, () -> hist.registrar(new TransaccionRegistrada(" ", "CTA", 10)));
    }
}
