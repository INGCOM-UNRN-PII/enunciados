package ar.unrn;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BuscadorEnArchivo {
    public static List<String> buscarLineas(Path archivo, String subcadena, boolean ignorarMayusculas)
            throws IOException {
        if (archivo == null || subcadena == null || subcadena.isEmpty()) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        List<String> resultados = new ArrayList<>();
        String aguja = ignorarMayusculas ? subcadena.toLowerCase(Locale.ROOT) : subcadena;
        try (BufferedReader br = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            String linea;
            int nro = 0;
            while ((linea = br.readLine()) != null) {
                nro++;
                String pajar = ignorarMayusculas ? linea.toLowerCase(Locale.ROOT) : linea;
                if (pajar.contains(aguja)) {
                    resultados.add(nro + ": " + linea);
                }
            }
        }
        return resultados;
    }
}
