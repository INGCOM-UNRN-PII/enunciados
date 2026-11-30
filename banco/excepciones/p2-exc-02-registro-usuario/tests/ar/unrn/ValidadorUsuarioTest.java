package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorUsuarioTest {
    @Test
    @DisplayName("Registra usuario válido sin lanzar excepciones")
    void usuarioValido() {
        assertDoesNotThrow(() -> ValidadorUsuario.registrar("Lucia", 22, "lucia@unrn.edu.ar"));
    }

    @Test
    @DisplayName("Reporta campo nombre ante nombre corto")
    void nombreInvalido() {
        UsuarioInvalidoException ex = assertThrows(UsuarioInvalidoException.class,
            () -> ValidadorUsuario.registrar("Al", 25, "al@unrn.edu.ar"));
        assertEquals("nombre", ex.campo());
    }

    @Test
    @DisplayName("Reporta campo edad fuera de rango")
    void edadInvalida() {
        UsuarioInvalidoException ex = assertThrows(UsuarioInvalidoException.class,
            () -> ValidadorUsuario.registrar("Ana", 17, "ana@unrn.edu.ar"));
        assertEquals("edad", ex.campo());
    }

    @Test
    @DisplayName("Reporta campo email inválido")
    void emailInvalido() {
        UsuarioInvalidoException ex = assertThrows(UsuarioInvalidoException.class,
            () -> ValidadorUsuario.registrar("Ana", 20, "ana@dominio"));
        assertEquals("email", ex.campo());
    }
}
