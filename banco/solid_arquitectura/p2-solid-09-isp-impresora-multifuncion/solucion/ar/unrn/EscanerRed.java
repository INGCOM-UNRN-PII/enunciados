package ar.unrn;

public class EscanerRed implements Escaneable {
    @Override
    public String escanear(String origen) {
        if (origen == null || origen.isBlank()) {
            throw new IllegalArgumentException("Origen vacío");
        }
        return "[ESCANEADO:" + origen + "]";
    }
}
