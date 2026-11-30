package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class FlotaLspTest {
    @Test
    @DisplayName("Elige el vehículo más económico con autonomía suficiente")
    void eligeMasEconomico() {
        Transporte nafta = new VehiculoCombustion("AA111AA", 40, 0.1, 1000); // 400 km, 100/km
        Transporte elec = new VehiculoElectrico("BB222BB", 20, 0.2, 200);   // 100 km, 40/km
        PlanificadorFlota plan = new PlanificadorFlota();

        assertEquals("BB222BB", plan.elegirMasEconomico(List.of(nafta, elec), 80).orElseThrow().patente());
        assertEquals("AA111AA", plan.elegirMasEconomico(List.of(nafta, elec), 200).orElseThrow().patente());
    }

    @Test
    @DisplayName("Retorna vacío si ningún vehículo alcanza el destino")
    void sinAutonomia() {
        Transporte elec = new VehiculoElectrico("BB222BB", 10, 0.2, 200); // 50 km
        assertTrue(new PlanificadorFlota().elegirMasEconomico(List.of(elec), 60).isEmpty());
    }

    @Test
    @DisplayName("Recargar batería y cargar combustible aumentan autonomía")
    void recarga() {
        VehiculoElectrico elec = new VehiculoElectrico("EV1", 10, 0.2, 100);
        assertEquals(50, elec.autonomiaKm(), 0.001);
        elec.recargarBateria(10);
        assertEquals(100, elec.autonomiaKm(), 0.001);
    }

    @Test
    @DisplayName("Lanza IllegalStateException si se consulta costo superando autonomía")
    void superaAutonomia() {
        Transporte v = new VehiculoCombustion("AA1", 5, 0.1, 100); // 50 km
        assertThrows(IllegalStateException.class, () -> v.costoViaje(51));
    }
}
