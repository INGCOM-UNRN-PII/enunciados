package ar.unrn;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RepositorioClinico {
    private final Map<String, List<ConsultaMedica>> historias = new HashMap<>();

    public void registrarConsulta(String dniPaciente, ConsultaMedica consulta) {
        if (dniPaciente == null || dniPaciente.isBlank() || dniPaciente.contains(";") || consulta == null) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        historias.computeIfAbsent(dniPaciente, k -> new ArrayList<>()).add(consulta);
    }

    public List<ConsultaMedica> historialDe(String dniPaciente) {
        List<ConsultaMedica> lista = historias.get(dniPaciente);
        if (lista == null) {
            return List.of();
        }
        List<ConsultaMedica> ordenada = new ArrayList<>(lista);
        ordenada.sort(Comparator.comparing(ConsultaMedica::fecha).reversed());
        return List.copyOf(ordenada);
    }

    public void guardarEnArchivo(Path archivo) throws IOException {
        if (archivo == null) {
            throw new IllegalArgumentException("Archivo nulo");
        }
        List<String> lineas = new ArrayList<>();
        for (var entry : historias.entrySet()) {
            String dni = entry.getKey();
            for (ConsultaMedica c : entry.getValue()) {
                lineas.add(String.join(";", dni, c.fecha().toString(), c.profesional(), c.diagnostico()));
            }
        }
        Files.write(archivo, lineas);
    }

    public static RepositorioClinico cargarDesdeArchivo(Path archivo) throws IOException {
        if (archivo == null) {
            throw new IllegalArgumentException("Archivo nulo");
        }
        RepositorioClinico repo = new RepositorioClinico();
        for (String linea : Files.readAllLines(archivo)) {
            if (linea.isBlank()) continue;
            String[] partes = linea.split(";", 4);
            if (partes.length != 4) {
                throw new IllegalArgumentException("Línea corrupta: " + linea);
            }
            repo.registrarConsulta(partes[0],
                    new ConsultaMedica(LocalDate.parse(partes[1]), partes[2], partes[3]));
        }
        return repo;
    }
}
