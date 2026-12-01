package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ParserBloquesIniTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Parsea múltiples secciones ignorando comentarios y líneas en blanco")
    void parseoValido() throws IOException, FormatoIniException {
        Path ini = tempDir.resolve("config.ini");
        Files.writeString(ini,
                "# Comentario general\n" +
                "[database]\n" +
                "host = localhost\n" +
                "port = 5432\n\n" +
                "; otro comentario\n" +
                "[app]\n" +
                "modo = prod\n");

        Map<String, Map<String, String>> res = new ParserBloquesIni().parsear(ini);
        assertEquals("localhost", res.get("database").get("host"));
        assertEquals("5432", res.get("database").get("port"));
        assertEquals("prod", res.get("app").get("modo"));
    }

    @Test
    @DisplayName("Lanza FormatoIniException si hay clave fuera de sección")
    void claveFueraDeSeccion() throws IOException {
        Path ini = tempDir.resolve("bad.ini");
        Files.writeString(ini, "clave=valor\n");
        assertThrows(FormatoIniException.class, () -> new ParserBloquesIni().parsear(ini));
    }

    @Test
    @DisplayName("Lanza FormatoIniException si la sección está vacía o la línea es inválida")
    void seccionVaciaOSintaxisMala() throws IOException {
        Path p1 = tempDir.resolve("s1.ini");
        Files.writeString(p1, "[  ]\n");
        assertThrows(FormatoIniException.class, () -> new ParserBloquesIni().parsear(p1));

        Path p2 = tempDir.resolve("s2.ini");
        Files.writeString(p2, "[sec]\nlinea_sin_igual\n");
        assertThrows(FormatoIniException.class, () -> new ParserBloquesIni().parsear(p2));
    }

    @Test
    @DisplayName("Rechaza ruta nula")
    void rutaNula() {
        assertThrows(IllegalArgumentException.class, () -> new ParserBloquesIni().parsear(null));
    }
}
