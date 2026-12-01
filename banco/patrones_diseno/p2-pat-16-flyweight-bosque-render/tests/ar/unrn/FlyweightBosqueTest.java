package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FlyweightBosqueTest {
    @Test
    @DisplayName("Reutiliza la misma instancia de EspecieArbol para árboles iguales")
    void reutilizaFlyweight() {
        var fabrica = new FabricaEspecies();
        var bosque = new Bosque(fabrica);
        bosque.plantar(1, 2, "Pino", "Verde", "Rugosa");
        bosque.plantar(5, 8, "Pino", "Verde", "Rugosa");
        bosque.plantar(9, 1, "Roble", "Otoñal", "Lisa");

        assertEquals(3, bosque.arboles().size());
        assertEquals(2, fabrica.cantidadEspeciesCacheadas());
        assertSame(bosque.arboles().get(0).especie(), bosque.arboles().get(1).especie());
    }

    @Test
    @DisplayName("Diferencia especies si cambia algún atributo intrínseco")
    void diferenciaEspecies() {
        var fabrica = new FabricaEspecies();
        var e1 = fabrica.obtener("Pino", "Verde", "Rugosa");
        var e2 = fabrica.obtener("Pino", "VerdeOscuro", "Rugosa");
        assertNotSame(e1, e2);
        assertEquals(2, fabrica.cantidadEspeciesCacheadas());
    }

    @Test
    @DisplayName("Rechaza nombre de especie en blanco")
    void rechazaNombreBlanco() {
        var fabrica = new FabricaEspecies();
        assertThrows(IllegalArgumentException.class, () -> fabrica.obtener(" ", "Verde", "Lisa"));
    }

    @Test
    @DisplayName("Lista de árboles del bosque es inmutable")
    void listaInmutable() {
        var bosque = new Bosque(new FabricaEspecies());
        assertThrows(UnsupportedOperationException.class, () -> bosque.arboles().clear());
    }
}
