## Cifrado César

Implementar una función que realice el cifrado César de una cadena, desplazando cada letra una cantidad fija de
posiciones en el alfabeto.

En el archivo `CesarApp`

```java
public static String cifrar(String cadena, int desplazamiento)

public static String decifrar(String cadena, int desplazamiento)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: César con desplazamiento 3: cada letra avanza 3 lugares en el alfabeto y al pasar la Z vuelve a la A (`(letra − 'A' + 3) % 26`).
type: trace_table
title: "cifrar(\"HOLA\", 3)"
operationHeader: Letra
operations: ["H", "O", "L", "A"]
columns: ["posición", "+ 3", "cifrada"]
rows: [[7, 10, "K"], [14, 17, "R"], [11, 14, "O"], [0, 3, "D"]]
```

## Tests

En la próxima clase veremos detalles, pero pueden tener una idea de como armarlos.
De momento, pueden ver como se construyen con el ejemplo para el ejercicio de Suma Lenta.
[`SumaAppTest`](src/test/java/ar/unrn/SumaAppTest.java)

La idea es tener código que pruebe por lo menos los casos principales del código que han
implementado, y que todos los ejercicios tengan su conjunto de tests.

Para los tests, estamos utilizando Junit 5, pueden consultar
su [manual](https://junit.org/junit5/docs/current/user-guide/)
por aca para más detalles, pero con lo que está construido el ejemplo de suma es mucho más que suficiente.

Es una herramienta _mucho_ más compleja de lo que vamos a ver como usar.

### Casos de ejemplo

A modo de ejemplo, casos de prueba para implementar.

**Ejercicio 2**

* Numero negativo
* Entre uno y cuatro dígitos

**Ejercicio 5**

* Factorial de 1
* Factorial de 5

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
