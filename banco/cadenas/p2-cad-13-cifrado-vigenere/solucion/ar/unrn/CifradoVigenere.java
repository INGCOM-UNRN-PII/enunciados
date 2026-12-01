package ar.unrn;

public class CifradoVigenere {
    private static void validar(String texto, String clave) {
        if (texto == null || clave == null || clave.isEmpty()) {
            throw new IllegalArgumentException("Texto o clave inválidos");
        }
        for (int i = 0; i < clave.length(); i++) {
            char c = clave.charAt(i);
            if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'))) {
                throw new IllegalArgumentException("La clave solo puede contener letras A-Z");
            }
        }
    }

    private static String transformar(String texto, String clave, int dir) {
        validar(texto, clave);
        StringBuilder sb = new StringBuilder(texto.length());
        int kIdx = 0;
        for (int i = 0; i < texto.length(); i++) {
            char ch = texto.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                char base = (ch >= 'A' && ch <= 'Z') ? 'A' : 'a';
                char kChar = Character.toUpperCase(clave.charAt(kIdx % clave.length()));
                int shift = (kChar - 'A') * dir;
                int offset = ((ch - base + shift) % 26 + 26) % 26;
                sb.append((char) (base + offset));
                kIdx++;
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static String cifrar(String texto, String clave) {
        return transformar(texto, clave, 1);
    }

    public static String descifrar(String texto, String clave) {
        return transformar(texto, clave, -1);
    }
}
