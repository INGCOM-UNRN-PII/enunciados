package ar.unrn;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class RegistroPlantillas {
    private final Map<String, PlantillaContrato> prototipos = new HashMap<>();

    public void registrar(String clave, PlantillaContrato plantilla) {
        if (clave == null || clave.isBlank()) throw new IllegalArgumentException("Clave inválida");
        prototipos.put(clave, Objects.requireNonNull(plantilla).clonar());
    }

    public PlantillaContrato crearDesde(String clave) {
        PlantillaContrato base = prototipos.get(clave);
        if (base == null) throw new IllegalArgumentException("Plantilla inexistente: " + clave);
        return base.clonar();
    }
}
