# WeatherViewerApp 🌤️

Aplicación móvil para Android desarrollada en Java que permite consultar el pronóstico del clima por ciudad de forma rápida y sencilla.

---

## 📱 ¿Cómo funciona la aplicación?

Al abrir **WeatherViewer**, la app carga automáticamente el pronóstico del clima para **Boston, MA, US** como ciudad por defecto. Desde la pantalla principal puedes:

1. Escribir el nombre de cualquier ciudad en el campo de texto (por ejemplo: `Quito, EC`, `Madrid, ES` o `Boston, MA, US`).
2. Presionar el botón azul con el ícono de verificación para realizar la búsqueda.
3. Ver la lista del pronóstico de los próximos días con:
   - **Ícono del clima** (soleado, nublado, lluvia, etc.).
   - **Día de la semana y descripción** del estado del tiempo.
   - **Temperatura mínima y máxima** (en °F).
   - **Porcentaje de humedad**.

> **Nota:** La aplicación obtiene los datos e íconos en tiempo real desde la API de **OpenWeatherMap**, por lo que necesita conexión a internet para funcionar. La clave de API (`api_key`) ya viene configurada en `app/src/main/res/values/strings.xml`, aunque puedes cambiarla por la tuya si lo deseas.

---

## 📋 Requisitos previos

- **Android Studio** instalado en tu computadora.
- Conexión a internet (para sincronizar Gradle la primera vez y consultar el clima).
- **Android 7.0 (API 24)** o superior en el dispositivo o emulador.

---

## 🚀 Cómo ejecutar la app rápidamente

Primero, abre la carpeta del proyecto en **Android Studio** y espera a que termine de sincronizar (Gradle Sync). Luego, elige una de las dos opciones siguientes:

---

### Opción 1: Con un teléfono Android por cable USB

1. **Activa las Opciones de desarrollador en tu teléfono:**
   - Ve a **Ajustes > Acerca del teléfono** (o *Información del teléfono*).
   - Toca **7 veces seguidas** sobre **Número de compilación** hasta que aparezca el mensaje *"¡Ahora eres desarrollador!"*.
2. **Activa la Depuración por USB:**
   - Regresa a **Ajustes > Sistema > Opciones de desarrollador** (en algunos teléfonos aparece directo en Ajustes).
   - Activa la opción **Depuración por USB**.
3. **Conecta el teléfono a la PC:**
   - Conecta el cable USB. Si el teléfono pregunta el modo de conexión, elige **Transferencia de archivos**.
   - En la pantalla del teléfono aparecerá una ventana preguntando *"¿Permitir depuración por USB?"*. Marca *Permitir siempre* y toca **Aceptar**.
4. **Ejecuta la app:**
   - En la barra superior de Android Studio, verifica que aparezca el nombre de tu teléfono.
   - Haz clic en el botón verde **Run (▶)** (o presiona `Shift + F10`).

---

### Opción 2: Con BlueStacks

1. **Abre BlueStacks** en tu computadora.
2. **Activa ADB en BlueStacks:**
   - Haz clic en el ícono de **Ajustes** (engranaje) en BlueStacks.
   - Ve a la pestaña **Avanzado**.
   - Activa la opción **Android Debug Bridge (ADB)**.
   - Toma nota del puerto que aparece ahí (normalmente es `127.0.0.1:5555`).
3. **Conecta BlueStacks con Android Studio (si no aparece automáticamente):**
   - Abre la pestaña **Terminal** dentro de Android Studio y ejecuta:
     ```bash
     adb connect 127.0.0.1:5555
     ```
   - *(Si el comando `adb` no es reconocido, usa la ruta de `platform-tools` de tu Android SDK o reinicia Android Studio con BlueStacks ya abierto).*
4. **Ejecuta la app:**
   - En la barra superior de Android Studio selecciona el dispositivo de BlueStacks (por ejemplo, `Samsung ...` o `127.0.0.1:5555`).
   - Haz clic en **Run (▶)** (`Shift + F10`) y la app se instalará y abrirá dentro de BlueStacks.

---

## 🛠️ Solución rápida de problemas

- **No aparece mi teléfono en Android Studio:** Prueba cambiar de puerto USB o de cable (algunos cables solo cargan y no transfieren datos) y asegúrate de haber aceptado el permiso de depuración en la pantalla del celular.
- **Error de conexión en la app (*"No se pudo conectar a OpenWeatherMap.org"*):** Verifica que el teléfono o BlueStacks tengan acceso a internet y que el nombre de la ciudad esté bien escrito.
