# Planes de Suscripción Streaming

Implementá `PlanSuscripcion` (abstracta) con `double precioMensual()`, `int pantallasSimultaneas()`, `boolean incluye4K()`.
Subclases:
- `PlanBasico`: `$3000`, 1 pantalla, sin 4K.
- `PlanEstandar`: `$5500`, 2 pantallas, sin 4K.
- `PlanFamiliar(int perfilesExtra)`: base `$8000`, 4 pantallas + `perfilesExtra` (`0 <= perfilesExtra <= 3`), con 4K; cada perfil extra suma `$1000` al precio mensual.
