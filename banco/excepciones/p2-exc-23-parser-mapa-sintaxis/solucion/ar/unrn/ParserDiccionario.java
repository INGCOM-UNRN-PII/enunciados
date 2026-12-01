package ar.unrn;

import java.util.LinkedHashMap;
import java.util.Map;

public class ParserDiccionario {
    public Map<String, String> parsear(String texto) throws SintaxisException {
        if (texto == null || texto.isBlank()) {
            throw new SintaxisException(0, "Texto vacío o nulo");
        }
        int inicio = 0;
        while (inicio < texto.length() && Character.isWhitespace(texto.charAt(inicio))) {
            inicio++;
        }
        if (texto.charAt(inicio) != '{') {
            throw new SintaxisException(inicio, "Se esperaba '{'");
        }
        int fin = texto.length() - 1;
        while (fin >= 0 && Character.isWhitespace(texto.charAt(fin))) {
            fin--;
        }
        if (texto.charAt(fin) != '}') {
            throw new SintaxisException(texto.length() - 1, "Se esperaba '}'");
        }

        String cuerpo = texto.substring(inicio + 1, fin);
        Map<String, String> resultado = new LinkedHashMap<>();
        if (cuerpo.isBlank()) {
            return resultado;
        }

        int offset = inicio + 1;
        String[] entradas = cuerpo.split(",", -1);
        for (String entrada : entradas) {
            int posEntrada = offset;
            offset += entrada.length() + 1;

            int eq = entrada.indexOf('=');
            if (eq == -1 || entrada.indexOf('=', eq + 1) != -1) {
                throw new SintaxisException(posEntrada, "Par clave=valor inválido");
            }
            String clave = entrada.substring(0, eq).trim();
            String valor = entrada.substring(eq + 1).trim();
            if (clave.isEmpty() || valor.isEmpty()) {
                throw new SintaxisException(posEntrada, "Clave o valor vacío");
            }
            if (resultado.containsKey(clave)) {
                throw new SintaxisException(posEntrada, "Clave duplicada: " + clave);
            }
            resultado.put(clave, valor);
        }
        return resultado;
    }
}
