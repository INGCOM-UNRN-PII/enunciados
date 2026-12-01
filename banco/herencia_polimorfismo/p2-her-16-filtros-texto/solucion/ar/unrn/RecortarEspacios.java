package ar.unrn;

public class RecortarEspacios implements FiltroTexto {
    @Override
    public String aplicar(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }
        return texto.trim().replaceAll("\s+", " ");
    }
}
