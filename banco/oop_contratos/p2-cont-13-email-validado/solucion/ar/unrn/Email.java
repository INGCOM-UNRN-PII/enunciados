package ar.unrn;

import java.util.Objects;

public final class Email {
    private final String valor;
    private final String usuario;
    private final String dominio;

    private Email(String valor, String usuario, String dominio) {
        this.valor = valor;
        this.usuario = usuario;
        this.dominio = dominio;
    }

    public static Email de(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("El email es obligatorio");
        }
        String norm = raw.trim().toLowerCase();
        if (norm.contains(" ")) {
            throw new IllegalArgumentException("El email no puede contener espacios");
        }
        int idx = norm.indexOf('@');
        if (idx <= 0 || idx != norm.lastIndexOf('@') || idx == norm.length() - 1) {
            throw new IllegalArgumentException("Formato de email inválido: " + raw);
        }
        String usuario = norm.substring(0, idx);
        String dominio = norm.substring(idx + 1);
        if (!dominio.contains(".") || dominio.startsWith(".") || dominio.endsWith(".")) {
            throw new IllegalArgumentException("Dominio inválido en email: " + raw);
        }
        return new Email(norm, usuario, dominio);
    }

    public String valor() {
        return valor;
    }

    public String usuario() {
        return usuario;
    }

    public String dominio() {
        return dominio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Email email)) return false;
        return valor.equals(email.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return valor;
    }
}
