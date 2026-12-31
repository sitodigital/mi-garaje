MI GARAJE — Proyecto Android inicial

Este proyecto contiene la primera pantalla de MI GARAJE. Todavía NO controla
ParkingDoor: GPS, Bluetooth y apertura automática se incorporarán después.

COMPILAR EL APK SIN ANDROID STUDIO (usando GitHub Actions)

1. Descarga y descomprime el ZIP.
2. Entra en github.com desde el móvil y crea un repositorio nuevo, por ejemplo:
   mi-garaje
   Déjalo vacío (sin README ni licencia).
3. Sube al repositorio todos los archivos y carpetas que contiene esta carpeta.
   Es importante incluir la carpeta oculta .github/workflows.
4. En GitHub abre la pestaña Actions.
5. Selecciona "Compilar MI GARAJE APK" y pulsa "Run workflow".
6. Cuando termine correctamente, abre la ejecución y descarga el artefacto
   "MI-GARAJE-debug".
7. Descomprime el artefacto en el móvil e instala app-debug.apk.

Si GitHub no muestra Actions, comprueba que las acciones estén habilitadas
en Settings > Actions > General.

Datos del proyecto:
- Nombre: MI GARAJE
- Paquete: com.pepitas.migaraje
- Kotlin
- minSdk 26 (Android 8.0)
- compileSdk 36
- Gradle 8.13 / Android Gradle Plugin 8.13.2

El APK debug es para pruebas y no está firmado para distribución pública.
