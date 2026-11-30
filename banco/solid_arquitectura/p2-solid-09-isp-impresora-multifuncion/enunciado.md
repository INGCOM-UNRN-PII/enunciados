# ISP — Segregación de capacidades en dispositivos de oficina

Aplicá el **Principio de Segregación de Interfaces (ISP)** en `ar.unrn` para evitar que una impresora simple deba implementar `escanear()` o `enviarFax()`.

## Especificación

1. Interfaces pequeñas y cohesivas:
   - `Imprimible`: `String imprimir(String documento)`
   - `Escaneable`: `String escanear(String origen)`
   - `EnviableFax`: `void enviarFax(String numeroDestino, String contenido)`

2. `ImpresoraBasica` (implementa solo `Imprimible`):
   - `imprimir(documento)`: si `documento == null || documento.isBlank()` lanza `IllegalArgumentException`. Devuelve `"[IMPRESO] " + documento`.

3. `EscanerRed` (implementa solo `Escaneable`):
   - `escanear(origen)`: si `origen == null || origen.isBlank()` lanza `IllegalArgumentException`. Devuelve `"[ESCANEADO:" + origen + "]"`.

4. `Multifuncion` (implementa `Imprimible`, `Escaneable`, `EnviableFax`):
   - `imprimir(doc)` -> `"[MF-IMPRESO] " + doc`
   - `escanear(origen)` -> `"[MF-ESCANEADO:" + origen + "]"`
   - `enviarFax(num, contenido)` -> registra el fax enviado en una lista interna `faxesEnviados()` con formato `num + ":" + contenido` (validando ambos no nulos ni en blanco).

5. `CentroCopiado` (clase):
   - `List<String> imprimirLote(Imprimible dispositivo, List<String> documentos)`
   - `String fotocopiar(Escaneable escaner, Imprimible impresora, String origen)`: escanea el origen y lo imprime en la impresora.
