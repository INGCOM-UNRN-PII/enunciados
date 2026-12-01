package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RepositorioClinicoTest {

    @Test
    @DisplayName("Devuelve historial ordenado de más reciente a más antigua")
    void historialOrdenado() {
        RepositorioClinico repo = new RepositorioClinico();
        repo.registrarConsulta("30111222", new ConsultaMedica(LocalDate.of(2026, 1, 10), "Dra. Paz", "Control"));
        repo.registrarConsulta("30111222", new ConsultaMedica(LocalDate.of(2026, 3, 5), "Dr. Gil", "Gripe"));

        List<ConsultaMedica> hist = repo.historialDe("30111222");
        assertEquals(2, hist.size());
        assertEquals("Gripe", hist.get(0).diagnostico());
        assertEquals("Control", hist.get(1).diagnostico());
    }

    @Test
    @DisplayName("Persiste y recarga consultas desde archivo temporal")
    void guardarYCargar(@TempDir Path tempDir) throws IOException {
        RepositorioClinico repo = new RepositorioClinico();
        repo.registrarConsulta("25123456", new ConsultaMedica(LocalDate.of(2026, 4, 2), "Dr. Diaz", "Apto"));
        Path archivo = tempDir.resolve("historias.txt");
        repo.guardarEnArchivo(archivo);

        RepositorioClinico cargado = RepositorioClinico.cargarDesdeArchivo(archivo);
        List<ConsultaMedica> hist = cargado.historialDe("25123456");
        assertEquals(1, hist.size());
        assertEquals("Dr. Diaz", hist.get(0).profesional());
    }

    @Test
    @DisplayName("Paciente sin consultas devuelve lista vacía")
    void pacienteSinHistorial() {
        RepositorioClinico repo = new RepositorioClinico();
        assertTrue(repo.historialDe("99999999").isEmpty());
    }

    @Test
    @DisplayName("Rechaza separadores ';' en los campos de texto")
    void rechazaSeparador() {
        assertThrows(IllegalArgumentException.class,
                () -> new ConsultaMedica(LocalDate.now(), "Dr;X", "Ok"));
    }
}
