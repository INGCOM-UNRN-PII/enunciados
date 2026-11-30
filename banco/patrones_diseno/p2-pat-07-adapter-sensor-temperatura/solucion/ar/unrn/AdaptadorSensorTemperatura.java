package ar.unrn;

import java.util.Objects;

public class AdaptadorSensorTemperatura implements SensorTemperaturaCelsius {
    private final SensorFahrenheitLegado legado;

    public AdaptadorSensorTemperatura(SensorFahrenheitLegado legado) {
        this.legado = Objects.requireNonNull(legado);
    }

    @Override
    public double leerCelsius() {
        return (legado.obtenerFahrenheit() - 32.0) * 5.0 / 9.0;
    }
}
