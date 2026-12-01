package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class VerificadorDependenciasTest {
    @Test
    @DisplayName("Resuelve conflictos eligiendo la versión mayor")
    void resuelveVersionMayor() {
        List<String> deps = List.of(
            "com.google.guava:guava:31.1.0",
            "org.slf4j:slf4j-api:1.7.36",
            "com.google.guava:guava:32.0.1"
        );
        Map<String, String> res = VerificadorDependencias.resolverConflictos(deps);
        assertEquals("32.0.1", res.get("com.google.guava:guava"));
        assertEquals("1.7.36", res.get("org.slf4j:slf4j-api"));
    }

    @Test
    @DisplayName("Identifica módulos con versiones conflictivas")
    void detectaConflictos() {
        List<String> deps = List.of(
            "a:b:1.0.0",
            "a:b:1.0.0",
            "c:d:1.0.0",
            "c:d:2.0.0"
        );
        assertEquals(Set.of("c:d"), VerificadorDependencias.modulosEnConflicto(deps));
    }

    @Test
    @DisplayName("Soporta lista vacía")
    void listaVacia() {
        assertTrue(VerificadorDependencias.resolverConflictos(List.of()).isEmpty());
        assertTrue(VerificadorDependencias.modulosEnConflicto(List.of()).isEmpty());
    }

    @Test
    @DisplayName("Rechaza coordenadas mal formadas o nulas")
    void coordenadasInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> VerificadorDependencias.resolverConflictos(null));
        assertThrows(IllegalArgumentException.class, () -> VerificadorDependencias.resolverConflictos(List.of("a:b:1.0")));
        assertThrows(IllegalArgumentException.class, () -> VerificadorDependencias.modulosEnConflicto(List.of("a:b:x.y.z")));
    }
}
