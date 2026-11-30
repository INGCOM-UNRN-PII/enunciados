package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class DispositivosIspTest {
    @Test
    @DisplayName("ImpresoraBasica imprime lote sin implementar capacidades innecesarias")
    void imprimeLote() {
        CentroCopiado centro = new CentroCopiado();
        List<String> res = centro.imprimirLote(new ImpresoraBasica(), List.of("A", "B"));
        assertEquals(List.of("[IMPRESO] A", "[IMPRESO] B"), res);
    }

    @Test
    @DisplayName("Fotocopia combinando EscanerRed e ImpresoraBasica")
    void fotocopiarCombinado() {
        CentroCopiado centro = new CentroCopiado();
        String res = centro.fotocopiar(new EscanerRed(), new ImpresoraBasica(), "DNI");
        assertEquals("[IMPRESO] [ESCANEADO:DNI]", res);
    }

    @Test
    @DisplayName("Multifunción soporta todas las interfaces segregadas")
    void multifuncionCompleta() {
        Multifuncion mf = new Multifuncion();
        assertEquals("[MF-IMPRESO] Nota", mf.imprimir("Nota"));
        assertEquals("[MF-ESCANEADO:Contrato]", mf.escanear("Contrato"));
        mf.enviarFax("2920-1234", "Hola");
        assertEquals(List.of("2920-1234:Hola"), mf.faxesEnviados());
    }

    @Test
    @DisplayName("Rechaza entradas vacías o nulas")
    void validaEntradas() {
        assertThrows(IllegalArgumentException.class, () -> new ImpresoraBasica().imprimir("  "));
        assertThrows(IllegalArgumentException.class, () -> new EscanerRed().escanear(null));
        assertThrows(IllegalArgumentException.class, () -> new Multifuncion().enviarFax("", "x"));
    }
}
