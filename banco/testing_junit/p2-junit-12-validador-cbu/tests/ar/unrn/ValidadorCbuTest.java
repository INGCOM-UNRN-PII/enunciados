package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ValidadorCbuTest {

    // Bloque1: 2850590 -> 2*7+8*1+5*3+0*9+5*7+9*1+0*3 = 14+8+15+0+35+9+0 = 81 -> (10-1)%10 = 9
    // Bloque2: 9400904181352 -> 9*3+4*9+0*7+0*1+9*3+0*9+4*7+1*1+8*3+1*9+3*7+5*1+2*3 = 27+36+0+0+27+0+28+1+24+9+21+5+6 = 184 -> (10-4)%10 = 6
    private static final String CBU_VALIDO = "2850590994009041813526";

    @Test
    @DisplayName("Acepta CBU válido con ambos dígitos verificadores correctos")
    void aceptaCbuValido() {
        assertTrue(ValidadorCbu.esValido(CBU_VALIDO));
    }

    @Test
    @DisplayName("Regresión: alterar el dígito verificador de bloque 1 o bloque 2 invalida el CBU")
    void detectaErrorEnDigitosVerificadores() {
        String malB1 = "2850590094009041813526";
        String malB2 = "2850590994009041813520";
        assertAll(
            () -> assertFalse(ValidadorCbu.esValido(malB1)),
            () -> assertFalse(ValidadorCbu.esValido(malB2))
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"123", "285059099400904181352A", "28505909940090418135260"})
    @DisplayName("Rechaza longitud incorrecta, caracteres no numéricos o null")
    void rechazaFormatosInvalidos(String cbu) {
        assertFalse(ValidadorCbu.esValido(cbu));
    }

    @Test
    @DisplayName("Acepta CBU cuyo dígito verificador calculado es 0 (suma múltiplo de 10)")
    void digitoVerificadorCero() {
        // 0000000 -> suma 0 -> verificador 0; bloque2: 0000000000000 -> suma 0 -> verificador 0
        assertTrue(ValidadorCbu.esValido("0000000000000000000000"));
    }
}
