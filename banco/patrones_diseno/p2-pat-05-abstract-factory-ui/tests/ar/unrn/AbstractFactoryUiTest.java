package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AbstractFactoryUiTest {
    @Test
    @DisplayName("Renderiza formulario completo con tema claro")
    void temaClaro() {
        FormularioLogin form = new FormularioLogin(new FabricaTemaClaro());
        assertEquals("[TextoClaro:Usuario] [BotonClaro:Ingresar]", form.renderizar());
    }

    @Test
    @DisplayName("Renderiza formulario completo con tema oscuro")
    void temaOscuro() {
        FormularioLogin form = new FormularioLogin(new FabricaTemaOscuro());
        assertEquals("[TextoOscuro:Usuario] [BotonOscuro:Ingresar]", form.renderizar());
    }

    @Test
    @DisplayName("Fábricas crean instancias de su familia correspondiente")
    void instanciasCoherentes() {
        FabricaComponentesUI f = new FabricaTemaOscuro();
        assertInstanceOf(BotonOscuro.class, f.crearBoton());
        assertInstanceOf(CuadroTextoOscuro.class, f.crearCuadroTexto());
    }

    @Test
    @DisplayName("Rechaza fábrica nula")
    void fabricaNula() {
        assertThrows(NullPointerException.class, () -> new FormularioLogin(null));
    }
}
