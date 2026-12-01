package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GeneradorBuildGradleTest {
    @Test
    @DisplayName("Valida coordenadas Maven group:artifact:version")
    void validaCoordenadas() {
        assertTrue(GeneradorBuildGradle.esCoordenadaValida("org.junit.jupiter:junit-jupiter:5.10.0"));
        assertFalse(GeneradorBuildGradle.esCoordenadaValida("org.junit:junit"));
        assertFalse(GeneradorBuildGradle.esCoordenadaValida("a::1.0"));
        assertFalse(GeneradorBuildGradle.esCoordenadaValida(null));
    }

    @Test
    @DisplayName("Genera script build.gradle con toolchain y dependencias")
    void generaScript() {
        String out = GeneradorBuildGradle.generar(
            "ar.unrn", "1.0.0", "ar.unrn.App", 21,
            List.of("com.google.code.gson:gson:2.11.0")
        );
        assertTrue(out.contains("id 'application'"));
        assertTrue(out.contains("group = 'ar.unrn'"));
        assertTrue(out.contains("JavaLanguageVersion.of(21)"));
        assertTrue(out.contains("mainClass = 'ar.unrn.App'"));
        assertTrue(out.contains("implementation 'com.google.code.gson:gson:2.11.0'"));
    }

    @Test
    @DisplayName("Rechaza versión de Java menor a 17")
    void rechazaJavaViejo() {
        assertThrows(IllegalArgumentException.class,
            () -> GeneradorBuildGradle.generar("ar.unrn", "1.0", "ar.unrn.App", 11, List.of()));
    }

    @Test
    @DisplayName("Rechaza dependencias inválidas o nulas")
    void rechazaDependenciasInvalidas() {
        assertThrows(IllegalArgumentException.class,
            () -> GeneradorBuildGradle.generar("ar.unrn", "1.0", "ar.unrn.App", 21, List.of("invalida")));
        assertThrows(IllegalArgumentException.class,
            () -> GeneradorBuildGradle.generar("ar.unrn", "1.0", "ar.unrn.App", 21, null));
    }
}
