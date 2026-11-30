package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class AlmacenClaveValorTest {

    @Test
    @DisplayName("Almacena, sobrescribe, lee y elimina claves")
    void operacionesBasicas(@TempDir Path tempDir) {
        Path db = tempDir.resolve("kv.db");
        AlmacenClaveValor kv = new AlmacenClaveValor(db);
        kv.poner("usuario", "ana");
        kv.poner("rol", "admin");
        kv.poner("usuario", "ana_m");

        assertEquals(2, kv.tamanio());
        assertEquals(Optional.of("ana_m"), kv.obtener("usuario"));
        assertTrue(kv.eliminar("rol"));
        assertFalse(kv.eliminar("rol"));
        assertEquals(Optional.empty(), kv.obtener("rol"));
    }

    @Test
    @DisplayName("Reconstruye el índice en memoria al reabrir un archivo existente")
    void reconstruyeIndiceAlReabrir(@TempDir Path tempDir) {
        Path db = tempDir.resolve("kv_reopen.db");
        AlmacenClaveValor kv1 = new AlmacenClaveValor(db);
        kv1.poner("k1", "v1");
        kv1.poner("k2", "v2");
        kv1.poner("k1", "v1_nuevo");
        kv1.eliminar("k2");

        AlmacenClaveValor kv2 = new AlmacenClaveValor(db);
        assertEquals(1, kv2.tamanio());
        assertEquals(Optional.of("v1_nuevo"), kv2.obtener("k1"));
        assertEquals(Optional.empty(), kv2.obtener("k2"));
    }

    @Test
    @DisplayName("Retorna vacío para claves inexistentes")
    void claveInexistente(@TempDir Path tempDir) {
        AlmacenClaveValor kv = new AlmacenClaveValor(tempDir.resolve("vacio.db"));
        assertEquals(Optional.empty(), kv.obtener("x"));
        assertEquals(0, kv.tamanio());
    }

    @Test
    @DisplayName("Valida claves y valores nulos o en blanco")
    void validaciones(@TempDir Path tempDir) {
        AlmacenClaveValor kv = new AlmacenClaveValor(tempDir.resolve("val.db"));
        assertThrows(IllegalArgumentException.class, () -> kv.poner("", "v"));
        assertThrows(IllegalArgumentException.class, () -> kv.poner("k", null));
    }
}
