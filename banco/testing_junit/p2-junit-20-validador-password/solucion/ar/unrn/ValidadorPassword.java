package ar.unrn;

public class ValidadorPassword {
    public boolean esSegura(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        boolean tieneMayus = false;
        boolean tieneMinus = false;
        boolean tieneDigito = false;
        boolean tieneSimbolo = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isWhitespace(c)) {
                return false;
            }
            if (Character.isUpperCase(c)) {
                tieneMayus = true;
            } else if (Character.isLowerCase(c)) {
                tieneMinus = true;
            } else if (Character.isDigit(c)) {
                tieneDigito = true;
            } else {
                tieneSimbolo = true;
            }
        }
        return tieneMayus && tieneMinus && tieneDigito && tieneSimbolo;
    }
}
