package ar.unrn;

public class ReemplazarTexto implements FiltroTexto {
    private final String buscar;
    private final String reemplazo;

    public ReemplazarTexto(String buscar, String reemplazo) {
        if (buscar == null || buscar.isEmpty() || reemplazo == null) {
            throw new IllegalArgumentException("Buscar no puede ser vacío y reemplazo no puede ser nulo");
        }
        this.buscar = buscar;
        this.reemplazo = reemplazo;
    }

    @Override
    public String aplicar(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }
        return texto.replace(buscar, reemplazo);
    }
}
