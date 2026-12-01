package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class JustificadorTexto {
    public static List<String> justificar(String texto, int ancho) {
        if (texto == null || ancho < 1) {
            throw new IllegalArgumentException("Texto o ancho inválidos");
        }
        String limpio = texto.trim();
        if (limpio.isEmpty()) {
            return List.of();
        }
        String[] palabras = limpio.split("\\s+");
        for (String p : palabras) {
            if (p.length() > ancho) {
                throw new IllegalArgumentException("Palabra excede el ancho: " + p);
            }
        }
        List<String> resultado = new ArrayList<>();
        int idx = 0;
        while (idx < palabras.length) {
            int lenPalabras = palabras[idx].length();
            int ultimo = idx + 1;
            while (ultimo < palabras.length && lenPalabras + 1 + palabras[ultimo].length() <= ancho) {
                lenPalabras += 1 + palabras[ultimo].length();
                ultimo++;
            }
            int cantPalabras = ultimo - idx;
            boolean esUltimaLinea = (ultimo == palabras.length);
            StringBuilder linea = new StringBuilder(ancho);

            if (esUltimaLinea || cantPalabras == 1) {
                for (int i = idx; i < ultimo; i++) {
                    if (i > idx) linea.append(' ');
                    linea.append(palabras[i]);
                }
                while (linea.length() < ancho) {
                    linea.append(' ');
                }
            } else {
                int totalChars = 0;
                for (int i = idx; i < ultimo; i++) totalChars += palabras[i].length();
                int espaciosTotales = ancho - totalChars;
                int huecos = cantPalabras - 1;
                int base = espaciosTotales / huecos;
                int extra = espaciosTotales % huecos;
                for (int i = idx; i < ultimo; i++) {
                    linea.append(palabras[i]);
                    if (i < ultimo - 1) {
                        int esp = base + ((i - idx) < extra ? 1 : 0);
                        linea.append(" ".repeat(esp));
                    }
                }
            }
            resultado.add(linea.toString());
            idx = ultimo;
        }
        return List.copyOf(resultado);
    }
}
