package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GestorSociosTest {

    private static class RepoEnMemoria implements RepositorioSocios {
        private final Map<String, Socio> datos = new HashMap<>();

        @Override
        public Optional<Socio> buscarPorDni(String dni) {
            return Optional.ofNullable(datos.get(dni));
        }

        @Override
        public void guardar(Socio socio) {
            datos.put(socio.dni(), socio);
        }
    }

    private GestorSocios gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorSocios(new RepoEnMemoria());
    }

    @Nested
    @DisplayName("Registro de socios")
    class Registro {
        @Test
        @DisplayName("Registra un socio nuevo como activo")
        void registroExitoso() {
            Socio s = gestor.registrar("30111222", "Lucía");
            assertTrue(s.activo());
            assertTrue(gestor.estaActivo("30111222"));
        }

        @Test
        @DisplayName("Impide registrar DNI duplicado")
        void dniDuplicado() {
            gestor.registrar("30111222", "Lucía");
            assertThrows(IllegalStateException.class, () -> gestor.registrar("30111222", "Otra"));
        }
    }

    @Nested
    @DisplayName("Bajas y consultas")
    class Bajas {
        @Test
        @DisplayName("Da de baja a un socio activo y rechaza segunda baja")
        void bajaExitosaYRepeticion() {
            gestor.registrar("40222333", "Mateo");
            gestor.darDeBaja("40222333");
            assertFalse(gestor.estaActivo("40222333"));
            assertThrows(IllegalStateException.class, () -> gestor.darDeBaja("40222333"));
        }

        @Test
        @DisplayName("Lanza NoSuchElementException si el socio no existe")
        void bajaInexistente() {
            assertThrows(NoSuchElementException.class, () -> gestor.darDeBaja("99999999"));
            assertFalse(gestor.estaActivo("99999999"));
        }
    }
}
