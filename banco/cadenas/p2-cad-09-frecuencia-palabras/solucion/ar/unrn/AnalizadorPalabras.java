package ar.unrn;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class AnalizadorPalabras {
    private static Map<String, Integer> frecuencias(String texto) {
        Map<String, Integer> mapa = new HashMap<>();
        if (texto == null || texto.isEmpty()) {
            return mapa;
        }
        StringBuilder palabra = new StringBuilder();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                palabra.append(Character.toLowerCase(c));
            } else if (palabra.length() > 0) {
                String p = palabra.toString();
                mapa.put(p, mapa.getOrDefault(p, 0) + 1);
                palabra.setLength(0);
            }
        }
        if (palabra.length() > 0) {
            String p = palabra.toString();
            mapa.put(p, mapa.getOrDefault(p, 0) + 1);
        }
        return mapa;
    }

    public static int contarPalabrasUnicas(String texto) {
        return frecuencias(texto).size();
    }

    public static String palabraMasFrecuente(String texto) {
        Map<String, Integer> mapa = frecuencias(texto);
        if (mapa.isEmpty()) {
            throw new IllegalArgumentException("No hay palabras en el texto");
        }
        String mejor = null;
        int maxFreq = -1;
        for (Map.Entry<String, Integer> entry : mapa.entrySet()) {
            int freq = entry.getValue();
            String p = entry.getKey();
            if (freq > maxFreq || (freq == maxFreq && p.compareTo(mejor) < 0)) {
                maxFreq = freq;
                mejor = p;
            }
        }
        return mejor;
    }
}
