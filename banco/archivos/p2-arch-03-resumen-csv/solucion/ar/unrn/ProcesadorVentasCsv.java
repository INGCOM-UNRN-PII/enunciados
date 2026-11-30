package ar.unrn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public class ProcesadorVentasCsv {
    private static Map<String, Double> agruparPorProducto(Path archivoCsv) throws IOException {
        if (archivoCsv == null) {
            throw new IllegalArgumentException("Ruta nula");
        }
        Map<String, Double> totales = new TreeMap<>();
        try (BufferedReader br = Files.newBufferedReader(archivoCsv, StandardCharsets.UTF_8)) {
            String header = br.readLine();
            if (header == null) {
                return totales;
            }
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] cols = linea.split(",", -1);
                if (cols.length != 3) {
                    throw new IllegalArgumentException("Fila CSV inválida: " + linea);
                }
                String producto = cols[0].trim();
                int cantidad = Integer.parseInt(cols[1].trim());
                double precio = Double.parseDouble(cols[2].trim());
                totales.merge(producto, cantidad * precio, Double::sum);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Número inválido en CSV", e);
        }
        return totales;
    }

    public static double calcularTotal(Path archivoCsv) throws IOException {
        double suma = 0.0;
        for (double v : agruparPorProducto(archivoCsv).values()) {
            suma += v;
        }
        return suma;
    }

    public static void escribirResumen(Path origenCsv, Path destinoTxt) throws IOException {
        if (destinoTxt == null) {
            throw new IllegalArgumentException("Destino nulo");
        }
        Map<String, Double> totales = agruparPorProducto(origenCsv);
        try (BufferedWriter bw = Files.newBufferedWriter(destinoTxt, StandardCharsets.UTF_8)) {
            for (Map.Entry<String, Double> e : totales.entrySet()) {
                bw.write(String.format(Locale.US, "%s: %.2f", e.getKey(), e.getValue()));
                bw.newLine();
            }
        }
    }
}
