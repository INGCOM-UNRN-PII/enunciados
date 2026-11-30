package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class GestorPartidaTest {

    @Test
    @DisplayName("Guarda, recupera y elimina el estado de partida")
    void cicloCompleto(@TempDir Path tempDir) {
        GestorPartida gestor = new GestorPartida();
        Path save = tempDir.resolve("saves/slot1.dat");
        EstadoPartida estado = new EstadoPartida("Martín", 5, 1420, List.of("Espada", "Poción"));

        gestor.guardarEstado(save, estado);
        assertEquals(Optional.of(estado), gestor.cargarEstado(save));
        assertTrue(gestor.eliminarGuardado(save));
        assertFalse(gestor.eliminarGuardado(save));
        assertEquals(Optional.empty(), gestor.cargarEstado(save));
    }

    @Test
    @DisplayName("Retorna Optional vacío cuando no existe archivo de guardado")
    void archivoInexistente(@TempDir Path tempDir) {
        GestorPartida gestor = new GestorPartida();
        assertEquals(Optional.empty(), gestor.cargarEstado(tempDir.resolve("vacio.dat")));
    }

    @Test
    @DisplayName("Lanza PersistenciaException si el archivo contiene otro tipo de objeto")
    void tipoIncorrecto(@TempDir Path tempDir) throws IOException {
        Path otro = tempDir.resolve("otro.dat");
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(otro))) {
            oos.writeObject("No soy un EstadoPartida");
        }
        GestorPartida gestor = new GestorPartida();
        assertThrows(PersistenciaException.class, () -> gestor.cargarEstado(otro));
    }

    @Test
    @DisplayName("Valida invariantes de EstadoPartida")
    void validaEstadoPartida() {
        assertThrows(IllegalArgumentException.class, () -> new EstadoPartida("", 1, 0, List.of()));
        assertThrows(IllegalArgumentException.class, () -> new EstadoPartida("Ana", 0, 10, List.of()));
        assertThrows(IllegalArgumentException.class, () -> new EstadoPartida("Ana", 1, -5, List.of()));
    }
}
