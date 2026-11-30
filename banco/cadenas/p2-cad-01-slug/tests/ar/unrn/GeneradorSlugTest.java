package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GeneradorSlugTest {
    @Test
    @DisplayName("Convierte título con acentos y espacios a slug")
    void tituloConAcentos() {
        assertEquals("programacion-2-ano-2026", GeneradorSlug.aSlug("Programación 2: ¡Año 2026!"));
    }

    @Test
    @DisplayName("Colapsa múltiples separadores y recorta extremos")
    void colapsaGuiones() {
        assertEquals("hola-mundo", GeneradorSlug.aSlug("  ---Hola   Mundo--- "));
    }

    @Test
    @DisplayName("Conserva dígitos y letras ASCII")
    void soloAlfanumerico() {
        assertEquals("tp1-ej3", GeneradorSlug.aSlug("TP1_Ej3"));
    }

    @Test
    @DisplayName("Lanza excepción si es nulo, vacío o sin alfanuméricos")
    void entradaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> GeneradorSlug.aSlug(null));
        assertThrows(IllegalArgumentException.class, () -> GeneradorSlug.aSlug("   "));
        assertThrows(IllegalArgumentException.class, () -> GeneradorSlug.aSlug("!!!---"));
    }
}
