package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class ServicioTokensTest {

    private AtomicReference<Instant> relojActual;
    private ServicioTokens servicio;

    @BeforeEach
    void setUp() {
        relojActual = new AtomicReference<>(Instant.parse("2026-06-01T10:00:00Z"));
        AtomicInteger seq = new AtomicInteger();
        servicio = new ServicioTokens(
                relojActual::get,
                () -> "TOK-" + seq.incrementAndGet(),
                Duration.ofSeconds(60)
        );
    }

    @Test
    @DisplayName("Token es válido antes de expirar e inválido en el instante exacto de expiración")
    void vigenciaYBordeExpiracion() {
        String tok = servicio.emitir("ana");
        assertEquals("TOK-1", tok);
        assertTrue(servicio.esValido(tok));

        relojActual.set(Instant.parse("2026-06-01T10:00:59Z"));
        assertTrue(servicio.esValido(tok));

        relojActual.set(Instant.parse("2026-06-01T10:01:00Z"));
        assertFalse(servicio.esValido(tok));
    }

    @Test
    @DisplayName("Token revocado deja de ser válido inmediatamente")
    void revocacion() {
        String tok = servicio.emitir("juan");
        assertTrue(servicio.esValido(tok));
        servicio.revocar(tok);
        assertFalse(servicio.esValido(tok));
    }

    @Test
    @DisplayName("Token inexistente o nulo es inválido")
    void tokenInexistente() {
        assertFalse(servicio.esValido("NO-EXISTE"));
        assertFalse(servicio.esValido(null));
    }

    @Test
    @DisplayName("Valida precondiciones de constructor y emisión")
    void precondiciones() {
        assertThrows(IllegalArgumentException.class,
                () -> new ServicioTokens(null, () -> "x", Duration.ofSeconds(10)));
        assertThrows(IllegalArgumentException.class,
                () -> new ServicioTokens(Instant::now, () -> "x", Duration.ZERO));
        assertThrows(IllegalArgumentException.class, () -> servicio.emitir(" "));
    }
}
