package ar.unrn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class UnificadorArchivos {
    public static int unificar(List<Path> origenes, Path destino) throws IOException {
        if (origenes == null || destino == null) {
            throw new IllegalArgumentException("Parámetros nulos");
        }
        int totalLineas = 0;
        try (BufferedWriter bw = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
            for (Path origen : origenes) {
                if (origen == null) {
                    throw new IllegalArgumentException("Ruta de origen nula");
                }
                try (BufferedReader br = Files.newBufferedReader(origen, StandardCharsets.UTF_8)) {
                    String linea;
                    while ((linea = br.readLine()) != null) {
                        bw.write(linea);
                        bw.newLine();
                        totalLineas++;
                    }
                }
            }
        }
        return totalLineas;
    }
}
