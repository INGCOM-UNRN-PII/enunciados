# Abstract Factory — Familias de componentes UI por tema

Implementá el patrón **Abstract Factory** en `ar.unrn` para construir interfaces de usuario coherentes según un tema visual (Claro u Oscuro).

## Especificación

1. Productos abstractos:
   - `Boton`: `String renderizar(String etiqueta)`
   - `CuadroTexto`: `String renderizar(String placeholder)`
2. Familia Tema Claro:
   - `BotonClaro`: `"[BotonClaro:" + etiqueta + "]"`
   - `CuadroTextoClaro`: `"[TextoClaro:" + placeholder + "]"`
3. Familia Tema Oscuro:
   - `BotonOscuro`: `"[BotonOscuro:" + etiqueta + "]"`
   - `CuadroTextoOscuro`: `"[TextoOscuro:" + placeholder + "]"`
4. `FabricaComponentesUI` (interfaz):
   - `Boton crearBoton()`
   - `CuadroTexto crearCuadroTexto()`
5. Fábricas concretas: `FabricaTemaClaro`, `FabricaTemaOscuro`.
6. `FormularioLogin` (cliente):
   - Constructor `FormularioLogin(FabricaComponentesUI fabrica)`.
   - `String renderizar()`: devuelve `cuadroTexto.renderizar("Usuario") + " " + boton.renderizar("Ingresar")`.
