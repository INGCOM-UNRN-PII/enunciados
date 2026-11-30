package ar.unrn;

public class CompresorRle {
    public static String comprimir(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("Texto nulo");
        }
        if (texto.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < texto.length()) {
            char c = texto.charAt(i);
            if (Character.isDigit(c)) {
                throw new IllegalArgumentException("No se permiten dígitos en la entrada");
            }
            int count = 1;
            while (i + count < texto.length() && texto.charAt(i + count) == c) {
                count++;
            }
            sb.append(count).append(c);
            i += count;
        }
        return sb.toString();
    }

    public static String descomprimir(String comprimido) {
        if (comprimido == null) {
            throw new IllegalArgumentException("Entrada nula");
        }
        if (comprimido.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < comprimido.length()) {
            int startDigits = i;
            while (i < comprimido.length() && Character.isDigit(comprimido.charAt(i))) {
                i++;
            }
            if (i == startDigits || i >= comprimido.length()) {
                throw new IllegalArgumentException("Formato RLE inválido");
            }
            int count = Integer.parseInt(comprimido.substring(startDigits, i));
            if (count <= 0) {
                throw new IllegalArgumentException("Cantidad debe ser positiva");
            }
            char c = comprimido.charAt(i++);
            sb.append(String.valueOf(c).repeat(count));
        }
        return sb.toString();
    }
}
