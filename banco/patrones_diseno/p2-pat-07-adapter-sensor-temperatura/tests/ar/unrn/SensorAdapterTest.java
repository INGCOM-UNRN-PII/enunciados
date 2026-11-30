package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SensorAdapterTest {
    @Test
    @DisplayName("Convierte correctamente 32 F a 0 C y 212 F a 100 C")
    void conversionExacta() {
        assertEquals(0.0, new AdaptadorSensorTemperatura(new SensorFahrenheitLegado(32.0)).leerCelsius(), 0.001);
        assertEquals(100.0, new AdaptadorSensorTemperatura(new SensorFahrenheitLegado(212.0)).leerCelsius(), 0.001);
    }

    @Test
    @DisplayName("MonitorTermico detecta alerta cuando supera el umbral en Celsius")
    void alertaMonitor() {
        SensorTemperaturaCelsius sensor = new AdaptadorSensorTemperatura(new SensorFahrenheitLegado(104.0)); // 40 C
        MonitorTermico monitor = new MonitorTermico(sensor, 38.0);
        assertTrue(monitor.hayAlerta());
        assertEquals(40.0, monitor.temperaturaActualCelsius(), 0.001);
    }

    @Test
    @DisplayName("MonitorTermico no alerta cuando está en el umbral o por debajo")
    void sinAlerta() {
        SensorTemperaturaCelsius sensor = new AdaptadorSensorTemperatura(new SensorFahrenheitLegado(68.0)); // 20 C
        MonitorTermico monitor = new MonitorTermico(sensor, 20.0);
        assertFalse(monitor.hayAlerta());
    }

    @Test
    @DisplayName("Rechaza sensor legado o adaptador nulo")
    void rechazaNulos() {
        assertThrows(NullPointerException.class, () -> new AdaptadorSensorTemperatura(null));
        assertThrows(NullPointerException.class, () -> new MonitorTermico(null, 30.0));
    }
}
