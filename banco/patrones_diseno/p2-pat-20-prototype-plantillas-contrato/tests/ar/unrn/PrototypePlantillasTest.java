package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PrototypePlantillasTest {
    @Test
    @DisplayName("Clonación profunda aísla modificaciones en el clon respecto del original")
    void clonacionProfunda() {
        var registro = new RegistroPlantillas();
        var base = new PlantillaContrato("Alquiler", List.of("Plazo 24 meses"));
        registro.registrar("alquiler", base);

        PlantillaContrato c1 = registro.crearDesde("alquiler");
        c1.cambiarTitulo("Alquiler Juan");
        c1.agregarClausula("Sin mascotas");

        PlantillaContrato c2 = registro.crearDesde("alquiler");
        assertEquals("Alquiler", c2.titulo());
        assertEquals(List.of("Plazo 24 meses"), c2.clausulas());
        assertEquals(2, c1.clausulas().size());
    }

    @Test
    @DisplayName("Modificar objeto original luego de registrar no afecta al prototipo guardado")
    void aislaRegistro() {
        var registro = new RegistroPlantillas();
        var base = new PlantillaContrato("Servicios", List.of("C1"));
        registro.registrar("srv", base);
        base.agregarClausula("C2");
        assertEquals(List.of("C1"), registro.crearDesde("srv").clausulas());
    }

    @Test
    @DisplayName("Clave inexistente lanza IllegalArgumentException")
    void claveInexistente() {
        var registro = new RegistroPlantillas();
        assertThrows(IllegalArgumentException.class, () -> registro.crearDesde("no-existe"));
    }

    @Test
    @DisplayName("Rechaza título en blanco")
    void tituloInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new PlantillaContrato(" ", List.of()));
    }
}
