package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConvencionNombresTest {
    @Test
    @DisplayName("Acepta nombres en PascalCase")
    void nombresValidos() {
        assertTrue(ConvencionNombres.esNombreClaseValido("HolaApp"));
        assertTrue(ConvencionNombres.esNombreClaseValido("Cuenta2"));
    }

    @Test
    @DisplayName("Rechaza nombres con minúscula inicial o símbolos")
    void nombresInvalidos() {
        assertFalse(ConvencionNombres.esNombreClaseValido("holaApp"));
        assertFalse(ConvencionNombres.esNombreClaseValido("Hola_App"));
        assertFalse(ConvencionNombres.esNombreClaseValido(""));
        assertFalse(ConvencionNombres.esNombreClaseValido(null));
    }

    @Test
    @DisplayName("Detecta clases principales App válidas")
    void claseAppValida() {
        assertTrue(ConvencionNombres.esClasePrincipalApp("SumaApp"));
        assertFalse(ConvencionNombres.esClasePrincipalApp("App"));
        assertFalse(ConvencionNombres.esClasePrincipalApp("Suma"));
    }

    @Test
    @DisplayName("Rechaza clase App con guiones o minúscula inicial")
    void claseAppInvalida() {
        assertFalse(ConvencionNombres.esClasePrincipalApp("sumaApp"));
        assertFalse(ConvencionNombres.esClasePrincipalApp("Suma-App"));
    }
}
