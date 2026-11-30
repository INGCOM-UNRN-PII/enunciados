package ar.unrn;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ValidadorCsv {
    public static List<Integer> validarColumnas(Path archivo, int columnasEsperadas) throws IOException {
        if (archivo == null || columnasEsperadas <= 0) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        List<Integer> invalidas = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            String linea;
            int nro = 0;
            while ((linea = br.readLine()) != null) {
                nro++;
                if (linea.isBlank()) {
                    continue;
                }
                if (linea.split(",", -1).length != columnasEsperadas) {
                    invalidas.add(nro);
                }
            }
        }
        return invalidas;
    }
}
