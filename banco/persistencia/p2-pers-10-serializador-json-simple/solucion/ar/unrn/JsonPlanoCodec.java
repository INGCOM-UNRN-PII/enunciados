package ar.unrn;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class JsonPlanoCodec {
    public String serializar(Map<String, String> mapa) {
        if (mapa == null) {
            throw new IllegalArgumentException("El mapa no puede ser nulo");
        }
        StringBuilder sb = new StringBuilder("{");
        boolean primero = true;
        for (Map.Entry<String, String> e : mapa.entrySet()) {
            if (e.getKey() == null || e.getValue() == null) {
                throw new IllegalArgumentException("Claves y valores nulos no soportados");
            }
            if (!primero) sb.append(",");
            primero = false;
            sb.append('"').append(escapar(e.getKey())).append('"')
              .append(':')
              .append('"').append(escapar(e.getValue())).append('"');
        }
        sb.append("}");
        return sb.toString();
    }

    public Map<String, String> deserializar(String json) {
        if (json == null) {
            throw new IllegalArgumentException("JSON nulo");
        }
        Parser p = new Parser(json);
        return p.parseObjeto();
    }

    public void guardar(Path archivo, Map<String, String> mapa) {
        if (archivo == null) {
            throw new IllegalArgumentException("Archivo nulo");
        }
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            Files.writeString(archivo, serializar(mapa), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public Map<String, String> cargar(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("Archivo nulo");
        }
        if (Files.notExists(archivo)) {
            return Map.of();
        }
        try {
            return deserializar(Files.readString(archivo, StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private String escapar(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
    }

    private static class Parser {
        private final String s;
        private int pos = 0;

        Parser(String s) {
            this.s = s;
        }

        Map<String, String> parseObjeto() {
            Map<String, String> res = new LinkedHashMap<>();
            saltarEspacios();
            consumir('{');
            saltarEspacios();
            if (peek('}')) {
                pos++;
                saltarEspacios();
                asegurarFin();
                return res;
            }
            while (true) {
                saltarEspacios();
                String clave = parseString();
                saltarEspacios();
                consumir(':');
                saltarEspacios();
                String valor = parseString();
                res.put(clave, valor);
                saltarEspacios();
                if (peek(',')) {
                    pos++;
                } else if (peek('}')) {
                    pos++;
                    break;
                } else {
                    throw new IllegalArgumentException("Se esperaba ',' o '}' en posición " + pos);
                }
            }
            saltarEspacios();
            asegurarFin();
            return res;
        }

        private String parseString() {
            consumir('"');
            StringBuilder sb = new StringBuilder();
            while (pos < s.length()) {
                char c = s.charAt(pos++);
                if (c == '"') {
                    return sb.toString();
                }
                if (c == '\\') {
                    if (pos >= s.length()) {
                        throw new IllegalArgumentException("Escape incompleto");
                    }
                    char esc = s.charAt(pos++);
                    switch (esc) {
                        case '"' -> sb.append('"');
                        case '\\' -> sb.append('\\');
                        case 'n' -> sb.append('\n');
                        default -> throw new IllegalArgumentException("Escape desconocido: \\" + esc);
                    }
                } else {
                    sb.append(c);
                }
            }
            throw new IllegalArgumentException("Cadena JSON sin cerrar");
        }

        private void consumir(char esperado) {
            if (pos >= s.length() || s.charAt(pos) != esperado) {
                throw new IllegalArgumentException("Se esperaba '" + esperado + "' en posición " + pos);
            }
            pos++;
        }

        private boolean peek(char c) {
            return pos < s.length() && s.charAt(pos) == c;
        }

        private void saltarEspacios() {
            while (pos < s.length() && Character.isWhitespace(s.charAt(pos))) {
                pos++;
            }
        }

        private void asegurarFin() {
            if (pos != s.length()) {
                throw new IllegalArgumentException("Contenido extra al final del JSON");
            }
        }
    }
}
