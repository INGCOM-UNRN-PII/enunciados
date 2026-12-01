package ar.unrn;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MigradorCsvProductos {
    public ResultadoMigracion migrar(Path origenV1, Path destinoV2, String monedaPorDefecto) throws IOException {
        if (origenV1 == null || !Files.exists(origenV1)) {
            throw new IllegalArgumentException("Archivo origen inexistente");
        }
        if (monedaPorDefecto == null || monedaPorDefecto.isBlank()) {
            throw new IllegalArgumentException("Moneda inválida");
        }
        List<String> lineas = Files.readAllLines(origenV1, StandardCharsets.UTF_8);
        List<String> salida = new ArrayList<>();
        salida.add("id,nombre,precio,moneda,activo");

        int migradas = 0;
        int omitidas = 0;
        boolean primera = true;
        for (String linea : lineas) {
            if (linea.isBlank()) continue;
            if (primera && linea.trim().equalsIgnoreCase("id,nombre,precio")) {
                primera = false;
                continue;
            }
            primera = false;
            String[] cols = linea.split(",", -1);
            if (cols.length != 3 || cols[0].isBlank() || cols[1].isBlank()) {
                omitidas++;
                continue;
            }
            try {
                double precio = Double.parseDouble(cols[2].trim());
                if (precio < 0) {
                    omitidas++;
                    continue;
                }
                salida.add(cols[0].trim() + "," + cols[1].trim() + "," + cols[2].trim() + "," + monedaPorDefecto + ",true");
                migradas++;
            } catch (NumberFormatException e) {
                omitidas++;
            }
        }
        if (destinoV2.getParent() != null) Files.createDirectories(destinoV2.getParent());
        Files.write(destinoV2, salida, StandardCharsets.UTF_8);
        return new ResultadoMigracion(migradas, omitidas);
    }
}
