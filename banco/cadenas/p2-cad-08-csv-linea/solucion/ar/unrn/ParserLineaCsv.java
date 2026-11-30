package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class ParserLineaCsv {
    public static List<String> dividirCampos(String linea) {
        if (linea == null) {
            throw new IllegalArgumentException("Línea nula");
        }
        if (linea.isEmpty()) {
            return List.of();
        }
        List<String> campos = new ArrayList<>();
        StringBuilder actual = new StringBuilder();
        boolean enComillas = false;
        for (int i = 0; i < linea.length(); i++) {
            char c = linea.charAt(i);
            if (enComillas) {
                if (c == '"') {
                    if (i + 1 < linea.length() && linea.charAt(i + 1) == '"') {
                        actual.append('"');
                        i++;
                    } else {
                        enComillas = false;
                    }
                } else {
                    actual.append(c);
                }
            } else {
                if (c == '"' && actual.length() == 0) {
                    enComillas = true;
                } else if (c == ',') {
                    campos.add(actual.toString());
                    actual.setLength(0);
                } else {
                    actual.append(c);
                }
            }
        }
        if (enComillas) {
            throw new IllegalArgumentException("Comillas sin cerrar en línea CSV");
        }
        campos.add(actual.toString());
        return campos;
    }
}
