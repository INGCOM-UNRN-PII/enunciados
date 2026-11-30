package ar.unrn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.TreeMap;

public class IndiceInvertidoArchivo {
    public static int generarIndice(Path origen, Path destino) throws IOException {
        if (origen == null || destino == null) {
            throw new IllegalArgumentException("Rutas nulas");
        }
        Map<String, Integer> freq = new TreeMap<>();
        try (BufferedReader br = Files.newBufferedReader(origen, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < linea.length(); i++) {
                    char c = linea.charAt(i);
                    if (Character.isLetterOrDigit(c)) {
                        sb.append(Character.toLowerCase(c));
                    } else if (sb.length() > 0) {
                        freq.merge(sb.toString(), 1, Integer::sum);
                        sb.setLength(0);
                    }
                }
                if (sb.length() > 0) {
                    freq.merge(sb.toString(), 1, Integer::sum);
                }
            }
        }
        try (BufferedWriter bw = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
            for (Map.Entry<String, Integer> e : freq.entrySet()) {
                bw.write(e.getKey() + ": " + e.getValue());
                bw.newLine();
            }
        }
        return freq.size();
    }
}
