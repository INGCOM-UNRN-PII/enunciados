package ar.unrn;

public class SalaCine {
    private final boolean[] ocupados;

    public SalaCine(int cantidadAsientos) {
        if (cantidadAsientos <= 0) {
            throw new IllegalArgumentException("Cantidad inválida");
        }
        this.ocupados = new boolean[cantidadAsientos];
    }

    private void validarIndice(int numeroAsiento) {
        if (numeroAsiento < 1 || numeroAsiento > ocupados.length) {
            throw new AsientoInexistenteException("Asiento inexistente: " + numeroAsiento);
        }
    }

    public void reservar(int numeroAsiento) throws AsientoOcupadoException {
        validarIndice(numeroAsiento);
        if (ocupados[numeroAsiento - 1]) {
            throw new AsientoOcupadoException("El asiento " + numeroAsiento + " ya está ocupado");
        }
        ocupados[numeroAsiento - 1] = true;
    }

    public void liberar(int numeroAsiento) {
        validarIndice(numeroAsiento);
        ocupados[numeroAsiento - 1] = false;
    }

    public int disponibles() {
        int count = 0;
        for (boolean o : ocupados) {
            if (!o) {
                count++;
            }
        }
        return count;
    }
}
