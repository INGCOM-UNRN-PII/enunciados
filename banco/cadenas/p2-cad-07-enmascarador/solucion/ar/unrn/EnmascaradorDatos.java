package ar.unrn;

public class EnmascaradorDatos {
    public static String enmascararTarjeta(String numero) {
        if (numero == null) {
            throw new IllegalArgumentException("Número nulo");
        }
        StringBuilder digitos = new StringBuilder();
        for (int i = 0; i < numero.length(); i++) {
            char c = numero.charAt(i);
            if (Character.isDigit(c)) {
                digitos.append(c);
            } else if (c != ' ' && c != '-') {
                throw new IllegalArgumentException("Carácter inválido en tarjeta");
            }
        }
        if (digitos.length() < 4) {
            throw new IllegalArgumentException("Se requieren al menos 4 dígitos");
        }
        String ultimos4 = digitos.substring(digitos.length() - 4);
        return "****-****-****-" + ultimos4;
    }

    public static String enmascararEmail(String email) {
        if (email == null) {
            throw new IllegalArgumentException("Email nulo");
        }
        String limpio = email.trim();
        int arroba = limpio.indexOf('@');
        if (arroba <= 0 || arroba != limpio.lastIndexOf('@') || arroba == limpio.length() - 1) {
            throw new IllegalArgumentException("Email inválido: " + email);
        }
        String dominio = limpio.substring(arroba + 1);
        return limpio.charAt(0) + "***@" + dominio;
    }
}
