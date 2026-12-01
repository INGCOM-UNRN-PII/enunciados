package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PlantillaContrato implements Clonable<PlantillaContrato> {
    private String titulo;
    private final List<String> clausulas;

    public PlantillaContrato(String titulo, List<String> clausulas) {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("Título inválido");
        this.titulo = titulo;
        this.clausulas = new ArrayList<>(Objects.requireNonNull(clausulas));
    }

    public String titulo() { return titulo; }

    public void cambiarTitulo(String nuevoTitulo) {
        if (nuevoTitulo == null || nuevoTitulo.isBlank()) throw new IllegalArgumentException("Título inválido");
        this.titulo = nuevoTitulo;
    }

    public List<String> clausulas() { return List.copyOf(clausulas); }

    public void agregarClausula(String clausula) {
        if (clausula == null || clausula.isBlank()) throw new IllegalArgumentException("Cláusula inválida");
        clausulas.add(clausula);
    }

    @Override
    public PlantillaContrato clonar() {
        return new PlantillaContrato(this.titulo, new ArrayList<>(this.clausulas));
    }
}
