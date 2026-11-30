# Proxy — Caché y control de acceso para documentos

Implementá el patrón **Proxy** en `ar.unrn` para controlar el acceso por rol y cachear las lecturas de un almacén de documentos costoso.

## Especificación

1. `AlmacenDocumentos` (interfaz):
   - `String obtenerContenido(String idDocumento)`
2. `AlmacenDocumentosReal` (sujeto real):
   - `AlmacenDocumentosReal(Map<String, String> documentos)`
   - `obtenerContenido(id)`: incrementa `cantidadLecturasReales()`, busca el documento; si no existe, lanza `IllegalArgumentException`.
   - `int cantidadLecturasReales()`.
3. `ProxyAlmacenDocumentos` (proxy, implementa `AlmacenDocumentos`):
   - `ProxyAlmacenDocumentos(AlmacenDocumentos real, String rolUsuario)`
   - Si `rolUsuario` no es `"ADMIN"` ni `"LECTOR"` (case-insensitive), lanza `SecurityException("Acceso denegado")` al invocar `obtenerContenido`.
   - Si tiene permiso, busca primero en su caché interna; si no está cacheado, delega en `real`, guarda en caché y devuelve el contenido.
