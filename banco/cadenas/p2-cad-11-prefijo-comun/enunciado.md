# Prefijo Común y Subcadena Común

Implementá en el paquete `ar.unrn` la clase `PrefijoComun` con:
- `public static String prefijoComunMasLargo(String[] cadenas)`
- `public static String subcadenaComunMasLarga(String a, String b)`

## Reglas
- `prefijoComunMasLargo(cadenas)`: si `cadenas == null` o algún elemento es `null`, lanza `IllegalArgumentException`. Si `cadenas.length == 0`, retorna `""`.
- `subcadenaComunMasLarga(a, b)`: si `a == null` o `b == null`, lanza `IllegalArgumentException`. Retorna la subcadena contigua común más larga; en caso de empate en longitud, retorna la primera que aparece en `a`.
