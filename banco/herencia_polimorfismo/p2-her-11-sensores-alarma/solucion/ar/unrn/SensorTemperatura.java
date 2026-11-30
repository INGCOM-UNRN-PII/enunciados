package ar.unrn;
public class SensorTemperatura implements Sensor {
    private final String id;
    private final double umbralMaximo;
    private double lecturaActual = 0.0;

    public SensorTemperatura(String id, double umbralMaximo) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID obligatorio");
        this.id = id;
        this.umbralMaximo = umbralMaximo;
    }

    public void actualizarLectura(double temp) { this.lecturaActual = temp; }
    @Override public String id() { return id; }
    @Override public boolean enAlerta() { return lecturaActual > umbralMaximo; }
}
