# Convenciones de nombres de clases Java y App

En la cátedra, las clases siguen PascalCase y las clases con método `main` terminan en `App`.
Implementá en el paquete `ar.unrn` la clase `ConvencionNombres` con:

- `public static boolean esNombreClaseValido(String nombre)`
- `public static boolean esClasePrincipalApp(String nombre)`

## Reglas
- `esNombreClaseValido`: `nombre` no debe ser `null` ni vacío, debe empezar con letra mayúscula ASCII (`'A'..'Z'`) y continuar solo con letras o dígitos ASCII (`'A'..'Z'`, `'a'..'z'`, `'0'..'9'`).
- `esClasePrincipalApp`: debe cumplir `esNombreClaseValido(nombre)`, terminar en `"App"` y tener longitud mayor a 3 (no basta con llamarse `"App"`).
