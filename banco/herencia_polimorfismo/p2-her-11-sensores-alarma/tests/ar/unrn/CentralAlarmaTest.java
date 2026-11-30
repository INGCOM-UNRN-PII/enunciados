package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CentralAlarmaTest {

    @Test
    @DisplayName("Central sin alertas inicialmente")
    void sinAlertasIniciales() {
        CentralAlarma central = new CentralAlarma();
        central.agregarSensor(new SensorTemperatura("T1", 50.0));
        central.agregarSensor(new SensorPuerta("P1"));
        assertFalse(central.hayAlerta());
        assertTrue(central.idsEnAlerta().isEmpty());
    }

    @Test
    @DisplayName("Detecta múltiples sensores en alerta polimórficamente")
    void detectaAlertas() {
        CentralAlarma central = new CentralAlarma();
        SensorTemperatura t = new SensorTemperatura("T1", 40.0);
        SensorPuerta p = new SensorPuerta("P1");
        central.agregarSensor(t);
        central.agregarSensor(p);

        t.actualizarLectura(45.0);
        p.abrir();

        assertTrue(central.hayAlerta());
        assertIterableEquals(List.of("T1", "P1"), central.idsEnAlerta());
    }

    @Test
    @DisplayName("Cerrar puerta y bajar temperatura apagan la alerta")
    void apagaAlertas() {
        CentralAlarma central = new CentralAlarma();
        SensorPuerta p = new SensorPuerta("P1");
        central.agregarSensor(p);
        p.abrir();
        assertTrue(central.hayAlerta());
        p.cerrar();
        assertFalse(central.hayAlerta());
    }

    @Test
    @DisplayName("Temperatura igual al umbral no dispara alerta")
    void temperaturaEnUmbralExacto() {
        SensorTemperatura t = new SensorTemperatura("T1", 50.0);
        t.actualizarLectura(50.0);
        assertFalse(t.enAlerta());
    }
}
