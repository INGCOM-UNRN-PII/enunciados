package ar.unrn;
public class SensorPuerta implements Sensor {
    private final String id;
    private boolean abierta = false;

    public SensorPuerta(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID obligatorio");
        this.id = id;
    }

    public void abrir() { this.abierta = true; }
    public void cerrar() { this.abierta = false; }
    @Override public String id() { return id; }
    @Override public boolean enAlerta() { return abierta; }
}
