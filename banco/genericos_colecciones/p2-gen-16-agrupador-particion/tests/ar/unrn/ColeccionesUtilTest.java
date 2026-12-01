package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class ColeccionesUtilTest {
    @Test
    @DisplayName("Agrupa palabras por longitud")
    void agruparPor() {
        Map<Integer, List<String>> res = ColeccionesUtil.agruparPor(
                List.of("sol", "mar", "luna", "estrella"), String::length);
        assertEquals(List.of("sol", "mar"), res.get(3));
        assertEquals(List.of("luna"), res.get(4));
        assertEquals(List.of("estrella"), res.get(8));
    }

    @Test
    @DisplayName("Particionar siempre incluye claves true y false")
    void particionar() {
        Map<Boolean, List<Integer>> res = ColeccionesUtil.particionar(List.of(2, 4, 6), n -> n % 2 == 0);
        assertEquals(List.of(2, 4, 6), res.get(true));
        assertEquals(List.of(), res.get(false));
    }

    @Test
    @DisplayName("Reduce valores acumulados por clave")
    void reducirPorClave() {
        record Venta(String rubro, int monto) {}
        List<Venta> ventas = List.of(
                new Venta("A", 100), new Venta("B", 50), new Venta("A", 200)
        );
        Map<String, Integer> totales = ColeccionesUtil.reducirPorClave(
                ventas, Venta::rubro, 0, (acc, v) -> acc + v.monto());
        assertEquals(300, totales.get("A"));
        assertEquals(50, totales.get("B"));
    }

    @Test
    @DisplayName("Rechaza argumentos nulos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> ColeccionesUtil.agruparPor(null, x -> x));
        assertThrows(IllegalArgumentException.class, () -> ColeccionesUtil.particionar(List.of(1), null));
        assertThrows(IllegalArgumentException.class, () -> ColeccionesUtil.reducirPorClave(List.of(), x -> x, 0, null));
    }
}
