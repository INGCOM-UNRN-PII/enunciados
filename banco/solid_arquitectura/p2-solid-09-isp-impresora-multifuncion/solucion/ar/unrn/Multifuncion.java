package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class Multifuncion implements Imprimible, Escaneable, EnviableFax {
    private final List<String> faxes = new ArrayList<>();

    @Override
    public String imprimir(String documento) {
        if (documento == null || documento.isBlank()) throw new IllegalArgumentException("Documento vacío");
        return "[MF-IMPRESO] " + documento;
    }

    @Override
    public String escanear(String origen) {
        if (origen == null || origen.isBlank()) throw new IllegalArgumentException("Origen vacío");
        return "[MF-ESCANEADO:" + origen + "]";
    }

    @Override
    public void enviarFax(String numeroDestino, String contenido) {
        if (numeroDestino == null || numeroDestino.isBlank() || contenido == null || contenido.isBlank()) {
            throw new IllegalArgumentException("Destino y contenido obligatorios");
        }
        faxes.add(numeroDestino + ":" + contenido);
    }

    public List<String> faxesEnviados() {
        return List.copyOf(faxes);
    }
}
