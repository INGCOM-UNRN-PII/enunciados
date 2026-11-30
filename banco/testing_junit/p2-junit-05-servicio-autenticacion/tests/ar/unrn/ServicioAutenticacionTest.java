package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ServicioAutenticacionTest {

    private Instant tiempoActual;
    private ServicioAutenticacion servicio;

    @BeforeEach
    void setUp() {
        tiempoActual = Instant.parse("2026-05-01T12:00:00Z");
        Map<String, String> usuarios = Map.of("ana", "secreto123");
        RepositorioUsuarios repo = u -> Optional.ofNullable(usuarios.get(u));
        Reloj reloj = () -> tiempoActual;
        servicio = new ServicioAutenticacion(repo, reloj);
    }

    @Test
    @DisplayName("Autentica con credenciales válidas")
    void loginExitoso() {
        assertTrue(servicio.autenticar("ana", "secreto123"));
    }

    @Test
    @DisplayName("Bloquea al usuario tras 3 intentos fallidos")
    void bloqueaTrasTresFallos() {
        assertFalse(servicio.autenticar("ana", "mal1"));
        assertFalse(servicio.autenticar("ana", "mal2"));
        assertFalse(servicio.autenticar("ana", "mal3"));
        assertThrows(UsuarioBloqueadoException.class, () -> servicio.autenticar("ana", "secreto123"));
    }

    @Test
    @DisplayName("Desbloquea automáticamente luego de 15 minutos")
    void desbloqueaTrasQuinceMinutos() {
        for (int i = 0; i < 3; i++) {
            servicio.autenticar("ana", "mal");
        }
        tiempoActual = tiempoActual.plus(Duration.ofMinutes(15));
        assertTrue(servicio.autenticar("ana", "secreto123"));
    }

    @Test
    @DisplayName("Un login exitoso reinicia el contador de intentos fallidos")
    void loginExitosoReiniciaContador() {
        assertFalse(servicio.autenticar("ana", "mal1"));
        assertFalse(servicio.autenticar("ana", "mal2"));
        assertTrue(servicio.autenticar("ana", "secreto123"));
        assertFalse(servicio.autenticar("ana", "mal3"));
        assertTrue(servicio.autenticar("ana", "secreto123"));
    }
}
