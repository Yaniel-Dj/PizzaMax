# Pizza-Max para Android

Aplicación Android WebView para abrir la web oficial dentro de una APK:

https://yaniel-dj.github.io/PizzaMax/

- Nombre: Pizza-Max
- Application ID: com.pizzeria.app
- SDK mínimo: Android 6.0 (API 23)
- Compilación: Java 17, Gradle 8.9, Android Gradle Plugin 8.7.3

## Compilación automática

El workflow `.github/workflows/build-pizzamax-apk.yml` compila la APK en GitHub Actions al modificar `android/**` o manualmente desde Actions.

Cuando termine correctamente:
1. Abre la pestaña **Actions** del repositorio.
2. Selecciona **Build Pizza-Max APK**.
3. Abre la ejecución más reciente.
4. Descarga el artefacto **Pizza-Max-APK**.
5. Descomprime el ZIP descargado y encontrarás `app-debug.apk`.

La aplicación carga la página web en vivo y necesita conexión a Internet. Los enlaces externos (WhatsApp, SMS, llamadas, correo, mapas) se envían a las aplicaciones correspondientes del dispositivo.

Esta compilación es una APK de depuración para pruebas. Para publicar en Google Play o distribuir una versión final firmada se debe configurar una clave de firma privada y generar una release.
