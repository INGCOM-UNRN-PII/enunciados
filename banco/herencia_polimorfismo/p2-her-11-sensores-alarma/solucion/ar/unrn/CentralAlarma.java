package ar.unrn;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CentralAlarma {
    private final List<Sensor> sensores = new ArrayList<>();

    public void agregarSensor(Sensor s) {
        sensores.add(Objects.requireNonNull(s));
    }

    public List<String> idsEnAlerta() {
        return sensores.stream().filter(Sensor::enAlerta).map(Sensor::id).toList();
    }

    public boolean hayAlerta() {
        return sensores.stream().anyMatch(Sensor::enAlerta);
    }
}
