package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class RepositorioEstudiantesCSVTest {

    @Test
    @DisplayName("Guarda, carga y busca estudiantes por legajo")
    void guardarCargarYBuscar(@TempDir Path tempDir) {
        RepositorioEstudiantesCSV repo = new RepositorioEstudiantesCSV();
        Path csv = tempDir.resolve("estudiantes.csv");
        List<Estudiante> lista = List.of(
                new Estudiante("UNRN-01", "Lucía Pérez", 8.5),
                new Estudiante("UNRN-02", "Juan Gómez", 7.25)
        );

        repo.guardarTodos(csv, lista);
        assertEquals(lista, repo.cargarTodos(csv));
        assertEquals(Optional.of(lista.get(1)), repo.buscarPorLegajo(csv, "UNRN-02"));
        assertEquals(Optional.empty(), repo.buscarPorLegajo(csv, "NO-EXISTE"));
    }

    @Test
    @DisplayName("Archivo inexistente retorna lista vacía")
    void archivoInexistente(@TempDir Path tempDir) {
        RepositorioEstudiantesCSV repo = new RepositorioEstudiantesCSV();
        assertTrue(repo.cargarTodos(tempDir.resolve("nada.csv")).isEmpty());
    }

    @Test
    @DisplayName("Rechaza encabezado inválido o línea malformada con PersistenciaException")
    void formatoInvalido(@TempDir Path tempDir) throws IOException {
        RepositorioEstudiantesCSV repo = new RepositorioEstudiantesCSV();
        Path badHeader = tempDir.resolve("bad_header.csv");
        Files.writeString(badHeader, "id,nombre,nota\n1,Ana,9\n");
        assertThrows(PersistenciaException.class, () -> repo.cargarTodos(badHeader));

        Path badRow = tempDir.resolve("bad_row.csv");
        Files.writeString(badRow, "legajo,nombre,promedio\n1,Ana,no-es-numero\n");
        assertThrows(PersistenciaException.class, () -> repo.cargarTodos(badRow));
    }

    @Test
    @DisplayName("Valida invariantes de Estudiante")
    void validaEstudiante() {
        assertThrows(IllegalArgumentException.class, () -> new Estudiante("1,2", "Ana", 8.0));
        assertThrows(IllegalArgumentException.class, () -> new Estudiante("1", "Ana", 10.5));
    }
}
