package ar.unrn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ProcesadorNotas {
    private static double parsearNota(String linea) {
        String[] cols = linea.split("\t", -1);
        if (cols.length != 3) {
            throw new IllegalArgumentException("Línea TSV inválida: " + linea);
        }
        double nota;
        try {
            nota = Double.parseDouble(cols[2].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Nota inválida", e);
        }
        if (nota < 0.0 || nota > 10.0) {
            throw new IllegalArgumentException("Nota fuera de rango: " + nota);
        }
        return nota;
    }

    public static double promedioGeneral(Path archivoTsv) throws IOException {
        if (archivoTsv == null) {
            throw new IllegalArgumentException("Ruta nula");
        }
        double suma = 0;
        int cant = 0;
        try (BufferedReader br = Files.newBufferedReader(archivoTsv, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                suma += parsearNota(linea);
                cant++;
            }
        }
        return cant == 0 ? 0.0 : suma / cant;
    }

    public static int exportarAprobados(Path origenTsv, Path destinoTsv) throws IOException {
        if (origenTsv == null || destinoTsv == null) {
            throw new IllegalArgumentException("Rutas nulas");
        }
        int aprobados = 0;
        try (BufferedReader br = Files.newBufferedReader(origenTsv, StandardCharsets.UTF_8);
             BufferedWriter bw = Files.newBufferedWriter(destinoTsv, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                if (parsearNota(linea) >= 6.0) {
                    bw.write(linea);
                    bw.newLine();
                    aprobados++;
                }
            }
        }
        return aprobados;
    }
}
