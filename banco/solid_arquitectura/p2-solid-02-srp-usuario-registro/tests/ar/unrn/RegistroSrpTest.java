package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class RegistroSrpTest {
    static class RepoMemoria implements RepositorioUsuarios {
        private final Map<String, Usuario> mapa = new HashMap<>();
        public boolean existeEmail(String email) { return mapa.containsKey(email); }
        public void guardar(Usuario u) { mapa.put(u.email(), u); }
        public Optional<Usuario> buscarPorEmail(String email) { return Optional.ofNullable(mapa.get(email)); }
    }

    @Test
    @DisplayName("Registra usuario válido, hashea contraseña y envía bienvenida")
    void registroExitoso() {
        List<Usuario> notificados = new ArrayList<>();
        ServicioRegistro srv = new ServicioRegistro(
                new ValidadorUsuario(),
                new CodificadorSha256(),
                new RepoMemoria(),
                notificados::add
        );
        Usuario u = srv.registrar("Ana@Ejemplo.com", "secreta123", "Ana");
        assertEquals("ana@ejemplo.com", u.email());
        assertNotEquals("secreta123", u.passwordHash());
        assertEquals(64, u.passwordHash().length());
        assertEquals(1, notificados.size());
    }

    @Test
    @DisplayName("Rechaza email duplicado sin enviar notificación")
    void rechazaDuplicado() {
        List<Usuario> notificados = new ArrayList<>();
        ServicioRegistro srv = new ServicioRegistro(
                new ValidadorUsuario(), new CodificadorSha256(), new RepoMemoria(), notificados::add);
        srv.registrar("a@b.com", "12345678", "A");
        assertThrows(IllegalStateException.class, () -> srv.registrar("A@B.COM", "12345678", "A2"));
        assertEquals(1, notificados.size());
    }

    @Test
    @DisplayName("Rechaza email inválido o contraseña corta")
    void validaDatos() {
        ServicioRegistro srv = new ServicioRegistro(
                new ValidadorUsuario(), new CodificadorSha256(), new RepoMemoria(), u -> {});
        assertThrows(IllegalArgumentException.class, () -> srv.registrar("sin-arroba", "12345678", "Ana"));
        assertThrows(IllegalArgumentException.class, () -> srv.registrar("a@b.com", "123", "Ana"));
        assertThrows(IllegalArgumentException.class, () -> srv.registrar("a@b.com", "12345678", "  "));
    }

    @Test
    @DisplayName("Codificador SHA-256 es determinista")
    void codificadorDeterminista() {
        CodificadorPassword cod = new CodificadorSha256();
        assertEquals(cod.codificar("clave1234"), cod.codificar("clave1234"));
        assertNotEquals(cod.codificar("clave1234"), cod.codificar("clave1235"));
    }
}
