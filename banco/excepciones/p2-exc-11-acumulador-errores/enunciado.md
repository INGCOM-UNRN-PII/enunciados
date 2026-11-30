# Acumulador de múltiples errores de validación

Implementá en el paquete `ar.unrn`:

1. `ValidacionMultipleException` (checked) que almacena `List<String> errores` (copia inmutable).
2. `ValidadorPedido` con:
   - `public static void validar(String cliente, int cantidadItems, double total) throws ValidacionMultipleException`
   - Reglas que deben evaluarse **todas** antes de lanzar la excepción:
     - Si `cliente == null || cliente.isBlank()`, agregá `"Cliente obligatorio"`.
     - Si `cantidadItems <= 0`, agregá `"Cantidad debe ser positiva"`.
     - Si `total < 0`, agregá `"Total no puede ser negativo"`.
   - Si la lista de errores no está vacía, lanzá `ValidacionMultipleException`.
