package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class ParserNotas {
    public List<ActaAlumno> parsear(List<String> lineas) {
        if (lineas == null) {
            throw new IllegalArgumentException("La lista de líneas no puede ser nula");
        }
        List<ActaAlumno> resultado = new ArrayList<>();
        for (String linea : lineas) {
            if (linea == null || linea.isBlank()) {
                continue;
            }
            String[] partes = linea.split(";", -1);
            if (partes.length != 5) {
                throw new IllegalArgumentException("Formato inválido: " + linea);
            }
            String legajo = partes[0].trim();
            String nombre = partes[1].trim();
            if (legajo.isEmpty() || nombre.isEmpty()) {
                throw new IllegalArgumentException("Legajo o nombre vacío: " + linea);
            }
            double n1 = parseNota(partes[2]);
            double n2 = parseNota(partes[3]);
            double n3 = parseNota(partes[4]);
            double promedio = Math.round(((n1 + n2 + n3) / 3.0) * 100.0) / 100.0;
            boolean aprobado = promedio >= 6.0 && n1 >= 4.0 && n2 >= 4.0 && n3 >= 4.0;
            resultado.add(new ActaAlumno(legajo, nombre, promedio, aprobado));
        }
        return resultado;
    }

    private double parseNota(String raw) {
        try {
            double n = Double.parseDouble(raw.trim());
            if (n < 0.0 || n > 10.0) {
                throw new IllegalArgumentException("Nota fuera de rango: " + n);
            }
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Nota no numérica: " + raw, e);
        }
    }
}
