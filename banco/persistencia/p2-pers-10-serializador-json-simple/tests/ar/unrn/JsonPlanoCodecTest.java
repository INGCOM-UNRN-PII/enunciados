package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class JsonPlanoCodecTest {
    private final JsonPlanoCodec codec = new JsonPlanoCodec();

    @Test
    @DisplayName("Serializa y deserializa mapa con caracteres escapados")
    void roundTripConEscapes() {
        Map<String, String> original = new LinkedHashMap<>();
        original.put("saludo", "Hola \"mundo\"\nLínea 2");
        original.put("ruta", "C:\\datos\\app");

        String json = codec.serializar(original);
        assertEquals(original, codec.deserializar(json));
    }

    @Test
    @DisplayName("Guarda y carga desde archivo")
    void archivoJson(@TempDir Path tempDir) {
        Path p = tempDir.resolve("data.json");
        Map<String, String> datos = Map.of("k1", "v1", "k2", "v2");
        codec.guardar(p, datos);
        assertEquals(datos, codec.cargar(p));
    }

    @Test
    @DisplayName("Soporta objeto vacío y archivo inexistente")
    void objetoVacio(@TempDir Path tempDir) {
        assertTrue(codec.deserializar(" {  } ").isEmpty());
        assertTrue(codec.cargar(tempDir.resolve("no.json")).isEmpty());
    }

    @Test
    @DisplayName("Rechaza JSON malformado")
    void jsonInvalido() {
        assertThrows(IllegalArgumentException.class, () -> codec.deserializar("{sin_comillas:\"1\"}"));
        assertThrows(IllegalArgumentException.class, () -> codec.deserializar("{\"a\":\"b\""));
        assertThrows(IllegalArgumentException.class, () -> codec.deserializar("{\"a\":\"b\"} extra"));
    }
}
