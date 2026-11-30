## [3.5] Editor de Documentos con Undo

- `Documento`, `Comando`, `Historial`.
- Cada acción del usuario genera un `Comando`.
- El `Historial` almacena comandos y puede ordenar "deshacer".
- **Restricción:** El `Historial` no sabe qué hace cada comando; solo ordena `comando.revertir(documento)`.

---

## Ejemplo de Documentación y Contratos

Es obligatorio documentar la colaboración entre objetos usando Javadoc y contratos:

```java
/**
 * Representa una bomba de agua que colabora con un tanque.
 */
public class Bomba {
    /**
     * Intenta bombear agua hacia un tanque.
     * @param tanque El tanque receptor.
     * @param cantidad Cantidad de litros a bombear.
     * @contract.pre {@code cantidad > 0 && tanque != null}
     * @contract.post El tanque ha sido notificado y su estado actualizado 
     *                según su capacidad.
     */
    public void bombear(Tanque tanque, double cantidad) {
        // ... implementación
    }
}
```

La sección `{@code ...}` indica que los `...` sea tratado como código y no como
etiquetas HTML, usar una notación "estilo" código para los contratos es opcional.
---

## Tips IA

- **Visualización:** Pedí a la IA que te genere un diagrama de clases en formato Mermaid para los ejercicios de la
  sección 2. Por ejemplo: "Generame el código Mermaid de un diagrama de clases para el ejercicio del Auto, Motor y
  Rueda".
- **Identificación de Responsabilidades:** Si no estás seguro de dónde poner un método, preguntá: "¿En el modelo
  Pedido-Producto, quién debería tener la responsabilidad de calcular el total, el Pedido o el Producto?".
- **Casos de Borde:** "Sugerime casos de prueba para una clase Reloj que maneja el cambio de día a las 23:59:59".
- **Refactorización:** Una vez que tu código funcione, pegalo y preguntá: "¿Cómo puedo mejorar el encapsulamiento de
  estas clases?".

## Reglas

Recuerden consultar las [reglas](config/reglas.md) generales del proyecto. En este TP prestaremos especial atención a:

- `0x2xxx`: Diseño de clases y POO (encapsulamiento, visibilidad, constructores).
- `0x1xxx`: Documentación exhaustiva de cada clase y método.

## Comando de verificación

```bash
./gradlew check
```
