# Video Hito 2 — guion de 90 segundos

## Requisitos (instructivo del curso)
- Contenido: explicación de la propuesta de solución al desafío, con avances y ejemplos.
- Duración máxima **90 segundos** · formato **.MP4** · resolución **720 px** · peso máximo **50 MB**.
- **Fondo monocolor** y **material de apoyo** sobre los avances (ej.: capturas de la app o la pantalla del emulador).
- Nombre del archivo: `VideoequipoX.mp4` (V mayúscula, “equipo” en minúscula, número de su equipo). Ej.: `Videoequipo3.mp4`.
- Sin el formato solicitado, el video no se comparte con el Socio Formador ni recibe retroalimentación.

## Guion sugerido (≈ 85 s)
| Tiempo | Qué decir | Qué mostrar |
|---|---|---|
| 0–10 s | Presentación del equipo y del desafío: la agencia registra ventas con fotos por mensajería y planillas manuales. | Portada con fondo monocolor |
| 10–25 s | Propuesta: app móvil que centraliza el registro y la validación de ventas, con trazabilidad. | Login → Menú |
| 25–45 s | Vendedor: registra una venta con validaciones, adjunta foto (cámara) o lee un QR, y la envía a revisión. | Formulario con un error visible y luego la venta guardada |
| 45–65 s | Encargado: revisa, valida / solicita corrección / rechaza; queda historial; también puede eliminar ventas no validadas. | Detalle de revisión e historial |
| 65–80 s | Tecnología: MVVM, Room (persiste al reiniciar), cámara y notificaciones locales. | Lista tras reiniciar la app |
| 80–90 s | Cierre: próximos pasos (supervisor, exportación, modo sin conexión). | Pantalla final |

## Dejarlo en 720p y bajo 50 MB (ffmpeg)
```
ffmpeg -i grabacion.mp4 -vf "scale=-2:720" -c:v libx264 -crf 28 -preset medium -c:a aac -b:a 96k Videoequipo1.mp4
```

## Subida con AzCopy (según el manual del curso)
1. `azcopy login` (con su correo institucional).
2. Reemplace `[RUTA]` por `sede/asignatura/seccion` en minúsculas y sin tildes (ej.: `puente-alto/desarrollo-aplicaciones-moviles/004D`):
```
azcopy copy "Videoequipo1.mp4" "https://stduocvalhito2x95v26.blob.core.windows.net/evidencias-estudiantes/[RUTA]/Videoequipo1.mp4" --overwrite=true
```
Verifique el nombre exacto del contenedor y de la asignatura en el manual: en el PDF los guiones se cortan por el salto de línea (es `evidencias-estudiantes` y `desarrollo-aplicaciones-moviles`). Guarde una captura de la terminal como comprobante.
