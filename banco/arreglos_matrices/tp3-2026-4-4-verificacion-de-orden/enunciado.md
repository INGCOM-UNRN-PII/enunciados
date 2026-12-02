## [4.4] Verificación de Orden

Implementar una función recursiva que determine si un arreglo dado se encuentra ordenado de forma ascendente.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: La verificación recursiva compara cada par vecino y delega el resto: si algún par está desordenado, la respuesta es `false` sin seguir.
type: call_tree
title: "estaOrdenado({1, 3, 3, 7})"
showOrder: true
root:
  call: "desde 0: 1 <= 3"
  returns: "true"
  children:
    - call: "desde 1: 3 <= 3"
      returns: "true"
      children:
        - call: "desde 2: 3 <= 7"
          returns: "true"
          children:
            - {call: "desde 3: fin", returns: "true (caso base)"}
```

## Tips IA

¿Qué podemos hacer en este TP con la ayuda de los modelos LLM para aprender más?

- **Explicación de Errores:** Si `gradlew check` falla, pegá el error y pedí a la IA que te explique qué significa en
  términos de Java, en lugar de pedirle que lo arregle.
- **Puente C -> Java:** Consultá las diferencias conceptuales. Por ejemplo: "¿Cómo se comporta un `String` en Java a
  diferencia de un array de `char` en C?" o "¿Qué reemplaza a los punteros cuando paso un objeto?".
- **Generación de Casos de Prueba:** Antes de programar, pedí a la IA que te sugiera casos de borde (edge cases) para un
  problema. Ejemplo: "¿Qué casos debería probar para una función que calcula el factorial?".
- **Revisión de Estilo y Reglas:** Una vez que tu código funcione, pegalo y preguntá: "¿Cómo puedo mejorar este código
  para que cumpla mejor con las reglas de Checkstyle o PMD?" o "¿Es esta la forma más idomática de escribir esto en
  Java?".
- **Pseudocódigo y Lógica:** Si te trabás en la lógica (ej. división lenta), pedí que te explique el algoritmo en pasos
  lógicos o pseudocódigo, sin mostrarte el código final en Java.
- **Interpretación de Reportes:** Usá la IA para entender los reportes de herramientas como SpotBugs o JaCoCo. "¿Qué me
  está queriendo decir este reporte de cobertura de JaCoCo?".
- **Documentación:** Pedí ayuda para redactar Javadoc que sea claro y profesional siguiendo los estándares del lenguaje.

## Reglas

Las [reglas](config/reglas.md) están en revisión continua y las podemos conversar
en [Discussions](https://github.com/orgs/INGCOM-UNRN-PII/discussions), estas revisan una gran cantidad de detalles.

📖 **Ver todas las reglas en**: [`config/reglas.md`](config/reglas.md)

Las reglas están categorizadas con numeración hexadecimal:

- `0x0xxx`: Nomenclatura y formato general
- `0x1xxx`: Documentación y comentarios
- `0x2xxx`: Diseño de clases y POO
- `0x3xxx`: Manejo de excepciones
- `0x4xxx`: Testing
- `0x5xxx`: Estructuras de control
- `0x6xxx`: Restricciones de programación funcional
- `0xExxx`: Errores comunes (Error-Prone)

## Comando de verificación completo

Ejecuta todas las verificaciones y genera reporte consolidado:

```bash
./gradlew check analyzeAll
```

Este comando ejecuta en orden:

1. Limpieza del proyecto
2. **Compilación** (Error Prone + NullAway automático)
3. **Tests unitarios** (incluyendo ArchUnit para arquitectura)
4. **Cobertura de código** (JaCoCo)
5. **Análisis estático** (Checkstyle, PMD, SpotBugs)
6. **Verificación calidad de tests** (sin lógica condicional)
7. **Reporte consolidado** (Informe Dredd)
