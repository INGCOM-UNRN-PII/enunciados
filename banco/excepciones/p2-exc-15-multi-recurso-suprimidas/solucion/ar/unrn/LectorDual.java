package ar.unrn;

import java.io.IOException;
import java.util.List;
import java.util.function.Supplier;

public class LectorDual {
    public ResultadoLectura leerCombinado(Supplier<CanalDatos> proveedorA, Supplier<CanalDatos> proveedorB)
            throws IOException {
        if (proveedorA == null || proveedorB == null) {
            throw new IllegalArgumentException("Los proveedores no pueden ser nulos");
        }
        try (CanalDatos a = proveedorA.get(); CanalDatos b = proveedorB.get()) {
            String datoA = a.leer();
            String datoB = b.leer();
            return new ResultadoLectura(datoA + "|" + datoB, List.of());
        }
    }

    public int contarSuprimidasAlFallar(Supplier<CanalDatos> proveedorA, Supplier<CanalDatos> proveedorB) {
        try {
            leerCombinado(proveedorA, proveedorB);
            return 0;
        } catch (IOException e) {
            return e.getSuppressed().length;
        }
    }
}
