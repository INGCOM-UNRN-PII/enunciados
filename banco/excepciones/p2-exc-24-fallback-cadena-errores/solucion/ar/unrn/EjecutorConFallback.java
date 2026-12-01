package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class EjecutorConFallback {
    private final List<ProveedorServicio> proveedores;

    public EjecutorConFallback(List<ProveedorServicio> proveedores) {
        if (proveedores == null || proveedores.isEmpty()) {
            throw new IllegalArgumentException("Debe haber al menos un proveedor");
        }
        for (ProveedorServicio p : proveedores) {
            if (p == null) {
                throw new IllegalArgumentException("Ningún proveedor puede ser nulo");
            }
        }
        this.proveedores = List.copyOf(proveedores);
    }

    public String ejecutar(String solicitud) throws EjecucionFallidaException {
        if (solicitud == null) {
            throw new IllegalArgumentException("La solicitud no puede ser nula");
        }
        List<EjecucionFallidaException> fallos = new ArrayList<>();
        for (ProveedorServicio proveedor : proveedores) {
            try {
                return proveedor.ejecutar(solicitud);
            } catch (EjecucionFallidaException e) {
                fallos.add(e);
            }
        }
        EjecucionFallidaException ultima = fallos.get(fallos.size() - 1);
        for (int i = 0; i < fallos.size() - 1; i++) {
            ultima.addSuppressed(fallos.get(i));
        }
        throw ultima;
    }
}
