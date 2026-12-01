package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class BancoWalTest {
    @TempDir Path tempDir;

    @Test
    @DisplayName("Recupera transacciones con COMMIT e ignora transacciones inconclusas")
    void recuperaSoloConfirmadas() throws IOException {
        Path wal = tempDir.resolve("banco.wal");
        var b1 = new BancoWal(wal);
        long tx1 = b1.iniciarTransaccion();
        b1.acreditar(tx1, "C1", 500.0);
        b1.confirmar(tx1);

        long tx2 = b1.iniciarTransaccion();
        b1.acreditar(tx2, "C1", 999.0);
        // Simulamos caída sin confirmar tx2

        var b2 = new BancoWal(wal);
        assertEquals(500.0, b2.saldo("C1"), 0.001);
        assertEquals(0.0, b2.saldo("INEXISTENTE"), 0.001);
    }

    @Test
    @DisplayName("Saldo no cambia antes del commit")
    void aislamientoAntesDeCommit() throws IOException {
        var b = new BancoWal(tempDir.resolve("banco.wal"));
        long tx = b.iniciarTransaccion();
        b.acreditar(tx, "C1", 100.0);
        assertEquals(0.0, b.saldo("C1"), 0.001);
        b.confirmar(tx);
        assertEquals(100.0, b.saldo("C1"), 0.001);
    }

    @Test
    @DisplayName("Acreditar en transacción inexistente lanza IllegalStateException")
    void txInexistente() throws IOException {
        var b = new BancoWal(tempDir.resolve("banco.wal"));
        assertThrows(IllegalStateException.class, () -> b.acreditar(99, "C1", 10.0));
    }

    @Test
    @DisplayName("Rechaza monto <= 0")
    void montoInvalido() throws IOException {
        var b = new BancoWal(tempDir.resolve("banco.wal"));
        long tx = b.iniciarTransaccion();
        assertThrows(IllegalArgumentException.class, () -> b.acreditar(tx, "C1", 0));
    }
}
