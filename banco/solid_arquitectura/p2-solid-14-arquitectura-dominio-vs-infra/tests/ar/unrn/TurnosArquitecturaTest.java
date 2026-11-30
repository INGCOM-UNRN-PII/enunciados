package ar.unrn;

import ar.unrn.dominio.*;
import ar.unrn.infraestructura.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class TurnosArquitecturaTest {
    @Test
    @DisplayName("Reserva turno en memoria y rechaza horario duplicado")
    void reservaEnMemoria() {
        RepositorioTurnos repo = new RepositorioTurnosMemoria();
        ServicioTurnos srv = new ServicioTurnos(repo);
        LocalDateTime fh = LocalDateTime.of(2026, 6, 1, 10, 0);

        srv.reservar("Ana", fh);
        assertEquals(1, repo.listarTodos().size());
        assertThrows(IllegalStateException.class, () -> srv.reservar("Luis", fh));
    }

    @Test
    @DisplayName("Persiste turnos en archivo CSV usando @TempDir")
    void persisteEnArchivo(@TempDir Path tempDir) {
        Path csv = tempDir.resolve("turnos.csv");
        RepositorioTurnos repo1 = new RepositorioTurnosArchivo(csv);
        ServicioTurnos srv = new ServicioTurnos(repo1);
        LocalDateTime fh = LocalDateTime.of(2026, 6, 2, 14, 30);
        srv.reservar("Carlos", fh);

        RepositorioTurnos repo2 = new RepositorioTurnosArchivo(csv);
        assertTrue(repo2.existeEnHorario(fh));
        assertEquals("Carlos", repo2.listarTodos().get(0).paciente());
    }

    @Test
    @DisplayName("Listar archivo inexistente devuelve lista vacía")
    void archivoInexistente(@TempDir Path tempDir) {
        RepositorioTurnos repo = new RepositorioTurnosArchivo(tempDir.resolve("no-existe.csv"));
        assertTrue(repo.listarTodos().isEmpty());
    }

    @Test
    @DisplayName("Valida datos del turno en el dominio")
    void validaDatosTurno() {
        ServicioTurnos srv = new ServicioTurnos(new RepositorioTurnosMemoria());
        assertThrows(IllegalArgumentException.class, () -> srv.reservar("  ", LocalDateTime.now()));
    }
}
