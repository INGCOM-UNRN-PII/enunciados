package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class CentroCopiado {
    public List<String> imprimirLote(Imprimible dispositivo, List<String> documentos) {
        if (dispositivo == null || documentos == null) throw new IllegalArgumentException("Argumentos nulos");
        List<String> salida = new ArrayList<>();
        for (String doc : documentos) {
            salida.add(dispositivo.imprimir(doc));
        }
        return salida;
    }

    public String fotocopiar(Escaneable escaner, Imprimible impresora, String origen) {
        if (escaner == null || impresora == null) throw new IllegalArgumentException("Dispositivos nulos");
        String escaneado = escaner.escanear(origen);
        return impresora.imprimir(escaneado);
    }
}
