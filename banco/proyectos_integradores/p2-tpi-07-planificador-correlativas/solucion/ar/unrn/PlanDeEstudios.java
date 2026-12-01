package ar.unrn;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class PlanDeEstudios {
    private final Map<String, Set<String>> correlativasDe = new HashMap<>();
    private final Map<String, Set<String>> dependientesDe = new HashMap<>();

    public void agregarMateria(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código inválido");
        }
        correlativasDe.putIfAbsent(codigo, new HashSet<>());
        dependientesDe.putIfAbsent(codigo, new HashSet<>());
    }

    public void agregarCorrelativa(String materia, String correlativa) {
        if (!correlativasDe.containsKey(materia) || !correlativasDe.containsKey(correlativa)) {
            throw new IllegalArgumentException("Materia inexistente");
        }
        if (materia.equals(correlativa)) {
            throw new IllegalArgumentException("Una materia no puede ser correlativa de sí misma");
        }
        correlativasDe.get(materia).add(correlativa);
        dependientesDe.get(correlativa).add(materia);
    }

    public List<String> materiasHabilitadas(Set<String> aprobadas) {
        if (aprobadas == null) {
            throw new IllegalArgumentException("El conjunto de aprobadas no puede ser nulo");
        }
        List<String> habilitadas = new ArrayList<>();
        for (var entry : correlativasDe.entrySet()) {
            String mat = entry.getKey();
            if (!aprobadas.contains(mat) && aprobadas.containsAll(entry.getValue())) {
                habilitadas.add(mat);
            }
        }
        Collections.sort(habilitadas);
        return List.copyOf(habilitadas);
    }

    public List<String> ordenSugerido() {
        Map<String, Integer> gradoEntrada = new HashMap<>();
        PriorityQueue<String> disponibles = new PriorityQueue<>();
        for (var entry : correlativasDe.entrySet()) {
            int deg = entry.getValue().size();
            gradoEntrada.put(entry.getKey(), deg);
            if (deg == 0) {
                disponibles.add(entry.getKey());
            }
        }
        List<String> orden = new ArrayList<>();
        while (!disponibles.isEmpty()) {
            String actual = disponibles.poll();
            orden.add(actual);
            for (String dep : dependientesDe.get(actual)) {
                int nuevo = gradoEntrada.get(dep) - 1;
                gradoEntrada.put(dep, nuevo);
                if (nuevo == 0) {
                    disponibles.add(dep);
                }
            }
        }
        if (orden.size() != correlativasDe.size()) {
            throw new IllegalStateException("Existe un ciclo de correlativas");
        }
        return List.copyOf(orden);
    }
}
