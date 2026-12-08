# NextBite

Aplicación en Kotlin y Jetpack Compose para organizar los alimentos de casa y las fechas de una ausencia. Los datos son simulados y se mantienen en memoria mientras la actividad está abierta.

## Ejecutar el proyecto

Abrir la carpeta en Android Studio, sincronizar Gradle y ejecutar `app` en un emulador con Android 7.0 o posterior. Se necesita el SDK de Android 37.1 para compilar.

## Pantallas y navegación

La aplicación arranca en el inventario. La barra superior permite añadir un alimento, editar una ausencia y volver al listado.

| Ruta | Pantalla |
| --- | --- |
| `inventario` | Listado de alimentos con `LazyColumn`. |
| `anadir` | Formulario de alta de un lote. |
| `editar/{ausenciaId}` | Edición de las fechas de una ausencia. |

Al pulsar Editar se navega a `editar/1`. El `NavHost` declara `ausenciaId` como un entero, lee el argumento y busca la ausencia con ese ID en los datos simulados. El formulario recibe el registro encontrado.

El alta valida los campos antes de añadir el lote al inventario. La edición valida las fechas antes de actualizar la ausencia. Los calendarios, el interruptor, las etiquetas y el selector de unidades funcionan desde sus callbacks. Al cerrar la actividad se pierden los cambios.

## Estructura y diseño

- `MainActivity`: inicia Compose y aplica el tema.
- `ui/NextBiteScreen.kt`: estado compartido, `Scaffold`, barra superior y `NavHost`.
- `data`: modelos, fechas y registros de prueba.
- `ui/lote`, `ui/ausencia` y `ui/inventario`: pantallas con su estado y eventos.
- `ui/components`: campos, selectores, botones, cabeceras y tarjetas reutilizables.
- `ui/theme`: colores y tipografía.
- `gradle/libs.versions.toml`: versiones y dependencias, incluida Navigation Compose.

Las funciones `Screen` gestionan los datos y el estado. Las funciones `Content` reciben los datos y callbacks para dibujar la interfaz. Hay un único `Scaffold` con una barra verde común. Los formularios agrupan los campos en tarjetas y se adaptan al ancho disponible. Los componentes reutilizables tienen KDoc y previews con datos de ejemplo en modo claro y oscuro.

## Capturas del emulador

### Inventario

<img src="docs/capturas/inventario.png" alt="Inventario al iniciar la aplicación" width="280">

### Añadir alimento

<img src="docs/capturas/anadir-lote.png" alt="Formulario de alta de un alimento" width="280"> <img src="docs/capturas/anadir-lote-inferior.png" alt="Fechas, interruptor, etiquetas y guardado" width="280">

### Editar ausencia

<img src="docs/capturas/editar-ausencia.png" alt="Edición de la ausencia recibida por la ruta" width="280">

## Comprobaciones

- `./gradlew :app:assembleDebug`: compilación correcta.
- `./gradlew :app:lintDebug`: sin errores ni advertencias de Compose. Se corrigió el orden del parámetro `modifier` del inventario. Quedan siete avisos sobre el SDK objetivo y versiones más recientes de herramientas y dependencias.
- Layout Inspector: revisión del árbol de composición, los límites de los componentes y los contadores de recomposición. Se comprobó un único `Scaffold`, el `NavHost`, los tres `IconButton` de la barra y el ID de la ausencia recibido en edición.
- Emulador: navegación, botón Atrás, alta válida, rechazo de campos vacíos, fechas inválidas y conservación de los cambios en memoria al volver al listado o a la edición.

- Antes de comprimir la entrega se ejecutó `Build > Clean Project` en Android Studio.

## Documentación oficial

- [Navigation Compose](https://developer.android.com/develop/ui/compose/navigation).
- [Elevación del estado](https://developer.android.com/develop/ui/compose/state-hoisting).
- [Modificadores](https://developer.android.com/develop/ui/compose/modifiers).
- [DatePicker](https://developer.android.com/develop/ui/compose/components/datepickers).
- [Previews](https://developer.android.com/develop/ui/compose/tooling/previews).
- [Layout Inspector](https://developer.android.com/studio/debug/layout-inspector).
- [Lint](https://developer.android.com/studio/write/lint).
