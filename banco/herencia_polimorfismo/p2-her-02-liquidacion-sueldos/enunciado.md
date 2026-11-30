# Liquidación de Sueldos

Implementá en `ar.unrn` la clase abstracta `Empleado` (`nombre`, `legajo`, `double calcularSueldo()`) y tres subclases:
- `EmpleadoEfectivo(String legajo, String nombre, double sueldoBasico, int antiguedadAnios)`: suma 2% por cada año de antigüedad sobre el básico.
- `EmpleadoPorHora(String legajo, String nombre, double valorHora, int horasTrabajadas)`: `valorHora * horasTrabajadas`.
- `EmpleadoComisionista(String legajo, String nombre, double sueldoBase, double ventasTotales, double porcentajeComision)`: `sueldoBase + ventasTotales * (porcentajeComision / 100.0)`.
- `LiquidadorSueldos`: `double totalNomina(List<Empleado> empleados)`.
