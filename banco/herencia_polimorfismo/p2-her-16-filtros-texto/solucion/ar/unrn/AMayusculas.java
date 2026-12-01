package ar.unrn;

public class AMayusculas implements FiltroTexto {
    @Override
    public String aplicar(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }
        return texto.toUpperCase();
    }
}
