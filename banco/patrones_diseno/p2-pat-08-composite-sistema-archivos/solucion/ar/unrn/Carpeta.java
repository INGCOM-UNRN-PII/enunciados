package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class Carpeta implements ElementoSistema {
    private final String nombre;
    private final List<ElementoSistema> hijos = new ArrayList<>();

    public Carpeta(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre de carpeta obligatorio");
        }
        this.nombre = nombre;
    }

    public void agregar(ElementoSistema elemento) {
        if (elemento == null || elemento == this) {
            throw new IllegalArgumentException("Elemento inválido");
        }
        hijos.add(elemento);
    }

    public List<ElementoSistema> hijos() { return List.copyOf(hijos); }
    @Override public String nombre() { return nombre; }

    @Override
    public long tamanioBytes() {
        return hijos.stream().mapToLong(ElementoSistema::tamanioBytes).sum();
    }

    @Override
    public int cantidadArchivos() {
        return hijos.stream().mapToInt(ElementoSistema::cantidadArchivos).sum();
    }
}
