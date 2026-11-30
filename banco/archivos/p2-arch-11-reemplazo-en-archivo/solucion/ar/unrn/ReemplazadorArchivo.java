package ar.unrn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReemplazadorArchivo {
    public static int reemplazarTexto(Path origen, Path destino, String buscar, String reemplazo)
            throws IOException {
        if (origen == null || destino == null || buscar == null || reemplazo == null || buscar.isEmpty()) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        int total = 0;
        try (BufferedReader br = Files.newBufferedReader(origen, StandardCharsets.UTF_8);
             BufferedWriter bw = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                int idx = 0;
                int desde = 0;
                StringBuilder sb = new StringBuilder();
                while ((idx = linea.indexOf(buscar, desde)) >= 0) {
                    sb.append(linea, desde, idx).append(reemplazo);
                    desde = idx + buscar.length();
                    total++;
                }
                sb.append(linea.substring(desde));
                bw.write(sb.toString());
                bw.newLine();
            }
        }
        return total;
    }
}
