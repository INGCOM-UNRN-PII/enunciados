package ar.unrn;

import java.util.Objects;

public class MonitorTermico {
    private final SensorTemperaturaCelsius sensor;
    private final double umbralAlertaCelsius;

    public MonitorTermico(SensorTemperaturaCelsius sensor, double umbralAlertaCelsius) {
        this.sensor = Objects.requireNonNull(sensor);
        this.umbralAlertaCelsius = umbralAlertaCelsius;
    }

    public boolean hayAlerta() {
        return sensor.leerCelsius() > umbralAlertaCelsius;
    }

    public double temperaturaActualCelsius() {
        return sensor.leerCelsius();
    }
}
