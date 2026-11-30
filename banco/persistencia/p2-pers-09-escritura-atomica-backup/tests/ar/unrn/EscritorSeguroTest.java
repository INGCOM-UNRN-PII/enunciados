package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class EscritorSeguroTest {

    @Test
    @DisplayName("Escribe archivo nuevo sin crear .bak y sin dejar temporales")
    void primeraEscritura(@TempDir Path tempDir) throws IOException {
        EscritorSeguro escritor = new EscritorSeguro();
        Path destino = tempDir.resolve("datos/estado.txt");
        escritor.escribirAtomico(destino, "version 1");

        assertEquals("version 1", Files.readString(destino));
        assertFalse(Files.exists(tempDir.resolve("datos/estado.txt.bak")));
    }

    @Test
    @DisplayName("Sobrescribir archivo existente genera .bak con la versión previa")
    void sobrescrituraConBackup(@TempDir Path tempDir) throws IOException {
        EscritorSeguro escritor = new EscritorSeguro();
        Path destino = tempDir.resolve("estado.txt");
        escritor.escribirAtomico(destino, "v1");
        escritor.escribirAtomico(destino, "v2");

        assertEquals("v2", Files.readString(destino));
        assertEquals("v1", Files.readString(tempDir.resolve("estado.txt.bak")));
    }

    @Test
    @DisplayName("Restaura desde archivo .bak cuando existe")
    void restaurarBackup(@TempDir Path tempDir) throws IOException {
        EscritorSeguro escritor = new EscritorSeguro();
        Path destino = tempDir.resolve("config.txt");
        escritor.escribirAtomico(destino, "bueno");
        escritor.escribirAtomico(destino, "corrupto");

        assertTrue(escritor.restaurarBackup(destino));
        assertEquals("bueno", Files.readString(destino));
    }

    @Test
    @DisplayName("Retorna false si no hay backup y valida argumentos nulos")
    void sinBackupYNulos(@TempDir Path tempDir) {
        EscritorSeguro escritor = new EscritorSeguro();
        assertFalse(escritor.restaurarBackup(tempDir.resolve("no.txt")));
        assertThrows(IllegalArgumentException.class, () -> escritor.escribirAtomico(null, "x"));
        assertThrows(IllegalArgumentException.class, () -> escritor.escribirAtomico(tempDir.resolve("a"), null));
    }
}
