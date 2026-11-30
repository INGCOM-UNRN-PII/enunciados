package ar.unrn;

import java.util.List;

public class LiquidadorSueldos {
    public double totalNomina(List<Empleado> empleados) {
        if (empleados == null) throw new IllegalArgumentException("Lista nula");
        return empleados.stream().mapToDouble(Empleado::calcularSueldo).sum();
    }
}
