# proyecto-gradle

Plantilla de proyectos empleando Gradle y configurado con:

1. [Checkstyle](https://checkstyle.sourceforge.io/)
2. [PMD](https://pmd.github.io/)
3. [SpotBugs](https://spotbugs.github.io/)
4. [JACOCO](https://www.jacoco.org/jacoco/)

Las reglas empleadas están orientadas para su uso en una cátedra por lo que se revisa
una gran cantidad de detalles. Las mismas están en revisión continua para ver lo que 
realmente hace falta aplicar.

Esta [ReviewDog](https://github.com/reviewdog/reviewdog) en el repositorio pero desactivado.

Implementar la persistencia de objetos de dominio implementando las interfaces `Almacenable`, `Dematerializable` y `Materializable` (serialización a `Map<String, Object>`) y su excepción `PersistenciaException` provistas en `starter/ar/unrn/persistencia/`.
