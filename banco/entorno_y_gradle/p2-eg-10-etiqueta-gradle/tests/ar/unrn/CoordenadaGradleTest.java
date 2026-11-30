package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CoordenadaGradleTest {
    @Test
    @DisplayName("Parsea coordenada válida y reconstruye notación")
    void parsearValida() {
        CoordenadaGradle c = CoordenadaGradle.parsear("org.junit.jupiter:junit-jupiter-api:5.12.2");
        assertEquals("org.junit.jupiter", c.group());
        assertEquals("junit-jupiter-api", c.artifact());
        assertEquals("5.12.2", c.version());
        assertEquals("org.junit.jupiter:junit-jupiter-api:5.12.2", c.comoNotacion());
    }

    @Test
    @DisplayName("Recorta espacios en los componentes")
    void recortaEspacios() {
        CoordenadaGradle c = new CoordenadaGradle(" ar.unrn ", " tp1 ", " 1.0 ");
        assertEquals("ar.unrn:tp1:1.0", c.comoNotacion());
    }

    @Test
    @DisplayName("Rechaza notación con cantidad incorrecta de partes")
    void cantidadIncorrecta() {
        assertThrows(IllegalArgumentException.class, () -> CoordenadaGradle.parsear("ar.unrn:tp1"));
        assertThrows(IllegalArgumentException.class, () -> CoordenadaGradle.parsear("a:b:c:d"));
        assertThrows(IllegalArgumentException.class, () -> CoordenadaGradle.parsear(null));
    }

    @Test
    @DisplayName("Rechaza componentes vacíos")
    void componenteVacio() {
        assertThrows(IllegalArgumentException.class, () -> CoordenadaGradle.parsear("ar.unrn::1.0"));
    }
}
