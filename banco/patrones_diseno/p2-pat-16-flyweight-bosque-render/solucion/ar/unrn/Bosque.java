package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Bosque {
    private final FabricaEspecies fabrica;
    private final List<ArbolPlantado> arboles = new ArrayList<>();

    public Bosque(FabricaEspecies fabrica) {
        this.fabrica = Objects.requireNonNull(fabrica);
    }

    public void plantar(int x, int y, String nombreEspecie, String color, String textura) {
        EspecieArbol especie = fabrica.obtener(nombreEspecie, color, textura);
        arboles.add(new ArbolPlantado(x, y, especie));
    }

    public List<ArbolPlantado> arboles() {
        return List.copyOf(arboles);
    }
}
