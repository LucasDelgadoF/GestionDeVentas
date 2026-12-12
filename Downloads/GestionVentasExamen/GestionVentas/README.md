# Gestión móvil del registro y validación de ventas

Proyecto semestral DSY1105 – Desarrollo de Aplicaciones Móviles (Caso 004D). Todos los datos, cuentas, montos y comisiones son ficticios.

## Integrantes
- Nombre Apellido 1
- Nombre Apellido 2

## Arquitectura
- **App Android:** Kotlin + Jetpack Compose + MVVM. Room se usa como caché local; la fuente de datos es el microservicio.
- **ms-usuarios (puerto 8081):** Spring Boot + Kotlin + Gradle + JPA + H2. Autenticación y perfiles.
- **ms-ventas (puerto 8082):** Spring Boot + Kotlin + Gradle + JPA + H2. Ventas, historial de cambios y catálogo de convenios.
- **API externa:** mindicador.cl (UF y dólar) consumida con Retrofit.

```
GestionVentas/
├── app/                        App Android
│   ├── keystore/gestionventas.jks
│   └── src/main/java/com/example/gestionventas/
│       ├── data/local/         Room (VentaEntity, HistorialEntity, ServicioEntity, DAOs)
│       ├── data/remote/        Retrofit (APIs, DTOs, mapeos, manejo de errores)
│       ├── data/repository/    VentaRepository, AuthRepository, IndicadoresRepository
│       ├── model/              UiState, validador, estados, comisiones
│       ├── viewmodel/          VentaViewModel, LoginViewModel, QrViewModel
│       ├── view/               Pantallas Compose
│       └── navigation/         AppNavigation
├── microservicios/
│   ├── ms-usuarios/
│   └── ms-ventas/
└── release/                    APK firmado
```

## Funcionalidades
**Vendedor:** login, registrar venta (cliente ficticio, convenio, monto, código de autorización, respaldo fotográfico), editar, enviar a revisión, enviar corrección, eliminar, filtros y búsqueda, cámara, lector QR, notificaciones locales.

**Encargado:** ver ventas recibidas, filtrar, revisar comprobante, validar / observar / rechazar con observaciones, historial de cambios, comisiones simuladas, derivación simulada al prestador, indicadores económicos desde la API externa.

## Endpoints

### ms-usuarios (http://localhost:8081)
| Método | Ruta | Descripción |
|---|---|---|
| POST | /api/usuarios/login | Inicia sesión. 200 con el usuario, 401 si las credenciales son inválidas |
| GET | /api/usuarios | Lista usuarios (sin claves) |

### ms-ventas (http://localhost:8082)
| Método | Ruta | Descripción |
|---|---|---|
| GET | /api/servicios | Catálogo de convenios/servicios |
| GET | /api/ventas | Lista de ventas |
| GET | /api/ventas/{id} | Detalle de una venta |
| GET | /api/ventas/{id}/historial | Historial de una venta |
| GET | /api/historial | Historial completo |
| POST | /api/ventas | Crea una venta (201). 409 si el código está duplicado, 400 si hay datos inválidos |
| PUT | /api/ventas/{id} | Actualiza una venta y registra el cambio de estado |
| DELETE | /api/ventas/{id} | Elimina (204). 409 si la venta está validada o gestionada |

### API externa (Retrofit)
| Método | URL | Uso |
|---|---|---|
| GET | https://mindicador.cl/api | UF y dólar del día en la pantalla de comisiones |

Consola de la base de datos de cada microservicio: `http://localhost:8081/h2-console` y `http://localhost:8082/h2-console` (JDBC URL `jdbc:h2:file:./data/usuariosdb` y `jdbc:h2:file:./data/ventasdb`, usuario `sa`, sin clave).

## Pasos para ejecutar
1. Requisitos: Android Studio (trae el JDK y Gradle necesarios) e internet en la primera ejecución.
2. Levantar los microservicios desde Android Studio:
   - File > Open > elegir la carpeta `microservicios` > This Window o New Window. Esperar el Gradle Sync.
   - Abrir el panel Gradle (derecha) > `microservicios` > `ms-usuarios` > Tasks > application > `bootRun` (doble clic).
   - Repetir con `ms-ventas` > Tasks > application > `bootRun`.
   - Alternativa en la pestaña Terminal de esa ventana: `./gradlew :ms-usuarios:bootRun` y, en otra terminal, `./gradlew :ms-ventas:bootRun`.
   - Al primer arranque se cargan usuarios, convenios y ventas ficticias.
3. En otra ventana de Android Studio, abrir la carpeta raíz `GestionVentas` y esperar el Gradle Sync.
4. Ejecutar la app en un emulador. El emulador accede al computador mediante `10.0.2.2`. En un teléfono físico, cambiar las URL en `data/remote/ApiConfig.kt` por la IP del computador.
5. Cuentas de prueba:

| Usuario | Clave | Perfil |
|---|---|---|
| vendedor1 | vend123 | Vendedor |
| vendedor2 | vend123 | Vendedor |
| encargado | enc123 | Encargado |

6. Pruebas unitarias: `./gradlew test` (cobertura: clic derecho en la carpeta `test` > Run with Coverage).

## APK firmado
- Llave: `app/keystore/gestionventas.jks` (alias `gestionventas`, clave `gestionventas2026`).
- Configuración: bloque `signingConfigs` y `buildTypes.release` en `app/build.gradle.kts`.
- Generar: `./gradlew assembleRelease`. El archivo queda en `app/build/outputs/apk/release/app-release.apk`; se copia a `release/`.

## Evidencias
Capturas del APK firmado, de la llave `.jks`, del tablero Trello y de la ejecución de pruebas en la carpeta `evidencias/`.
