# MesaYa

Aplicación móvil nativa para la gestión de reservas de restaurantes, desarrollada con Kotlin y Jetpack Compose mediante una arquitectura en capas y el patrón MVVM.

## Información académica

- Autora: Zaida Mejía.

- Universidad: Universidad Politécnica Salesiana.

- Carrera: Ingeniería de Software.

- Asignatura: Aplicaciones Móviles.

- Unidad: 1.

- Versión prevista: 1.0.

## Descripción

MesaYa permite consultar, crear y cancelar reservas de restaurantes mediante una interfaz gráfica moderna, desarrollada con una combinación de colores violeta y negro.

El proyecto tiene como propósito aplicar los fundamentos de arquitectura móvil, separación de responsabilidades, gestión del estado, ciclo de vida y pruebas unitarias.

## Funcionalidades

- Consultar las reservas registradas.

- Visualizar las reservas en orden cronológico.

- Crear reservas con restaurante, fecha, hora y cantidad de personas.

- Validar los datos ingresados.

- Cancelar reservas existentes.

- Aplicar la regla de cancelación de más de dos horas de anticipación.

- Mostrar mensajes de confirmación y error.

- Conservar el estado durante los cambios de configuración mediante ViewModel.

## Tecnologías utilizadas

- Kotlin.

- Android Studio.

- Jetpack Compose.

- Material Design 3.

- MVVM.

- ViewModel.

- StateFlow.

- JUnit.

- Gradle.

- Git y GitHub.

## Arquitectura del sistema

El proyecto utiliza una arquitectura en tres capas:

- Presentación: contiene la interfaz gráfica, el ViewModel y el estado observable.

- Dominio: contiene las entidades, los contratos del repositorio y los casos de uso.

- Datos: contiene la implementación del repositorio en memoria.

### Diagrama de arquitectura

```mermaid

flowchart TD

&#x20;   subgraph P["Capa de presentación"]

&#x20;       UI["Jetpack Compose"]

&#x20;       VM["ReservasViewModel"]

&#x20;       UI -->|Acciones| VM

&#x20;       VM -->|StateFlow| UI

&#x20;   end

&#x20;   subgraph D["Capa de dominio"]

&#x20;       CU["Casos de uso"]

&#x20;       E["Entidad Reserva"]

&#x20;       R["ReservasRepository"]

&#x20;       CU --> E

&#x20;       CU --> R

&#x20;   end

&#x20;   subgraph DA["Capa de datos"]

&#x20;       RI["ReservasRepositoryImpl"]

&#x20;       DB["Room - mejora futura"]

&#x20;       API["API REST - mejora futura"]

&#x20;       RI -.-> DB

&#x20;       RI -.-> API

&#x20;   end

&#x20;   VM --> CU

&#x20;   RI -.->|Implementa| R

```

Room y la API REST representan posibles ampliaciones futuras y no forman parte de la implementación actual.

## Patrón de diseño MVVM

Se seleccionó MVVM porque permite separar la interfaz gráfica de la lógica de presentación y gestionar el estado mediante ViewModel y StateFlow.

Los casos de uso contienen las reglas de negocio y dependen de una interfaz de repositorio, evitando el acoplamiento directo con la implementación de almacenamiento.

La inyección de dependencias mediante constructores facilita las pruebas unitarias y la sustitución del repositorio.

## Regla de negocio

Una reserva solamente puede cancelarse cuando faltan más de dos horas para su fecha y hora programadas.

| Tiempo restante | Resultado |

|---|---|

| 1 hora y 59 minutos | Cancelación rechazada |

| Exactamente 2 horas | Cancelación rechazada |

| 2 horas y 1 minuto | Cancelación permitida |

## Capturas de pantalla

### Pantalla principal

![Pantalla principal](docs/evidencias/01-pantalla-principal.png)

### Creación de reservas

![Formulario](docs/evidencias/04-formulario-reserva.png)

### Reserva registrada correctamente

![Reserva creada](docs/evidencias/05-reserva-creada.png)

### Cancelación rechazada

![Cancelación rechazada](docs/evidencias/02-cancelacion-rechazada.png)

### Cancelación exitosa

![Cancelación exitosa](docs/evidencias/03-cancelacion-exitosa.png)

### Validación de datos

![Validación](docs/evidencias/06-validacion-personas.png)

### Rotación de pantalla

Se verificó la conservación del estado de las reservas durante los cambios de orientación del dispositivo mediante ViewModel y StateFlow.

**Antes de la rotación:**

![Antes de rotar](docs/evidencias/10-rotacion-antes.png)

**Después de la rotación:**

![Después de rotar](docs/evidencias/11-rotacion-despues.png)

### Ciclo de vida

![Logcat](docs/evidencias/08-ciclo-de-vida.webp)

## Pruebas unitarias

Se implementaron ocho pruebas específicas del dominio mediante un Fake Repository y JUnit.

| Clase | Pruebas | Fallos |

|---|---:|---:|

| ListarReservasTest | 1 | 0 |

| CrearReservaTest | 3 | 0 |

| CancelarReservaTest | 4 | 0 |

| ExampleUnitTest | 1 | 0 |

| Total | 9 | 0 |

La ejecución inicial obtuvo una tasa de éxito del 100 %.

![Pruebas unitarias](docs/evidencias/09-pruebas-unitarias.webp)

## Requisitos de ejecución

- Android Studio.

- Android SDK compatible con la configuración del proyecto.

- Dispositivo físico o emulador Android.

- Android API 26 o superior.

- Git.

## Instrucciones de ejecución

1. Clonar o descargar este repositorio.

2. Abrir el proyecto MesaYa en Android Studio.

3. Esperar la sincronización de Gradle.

4. Seleccionar un dispositivo físico o emulador.

5. Presionar el botón Run para ejecutar la aplicación.

Para compilar desde PowerShell:

&#x20;   .\\gradlew.bat :app:assembleDebug

Para ejecutar las pruebas unitarias:

&#x20;   .\\gradlew.bat :app:testDebugUnitTest

Para abrir el informe de pruebas:

&#x20;   Start-Process ".\\app\\build\\reports\\tests\\testDebugUnitTest\\index.html"

## Optimización de recursos

La aplicación incorpora LazyColumn para el listado, gestión del estado mediante ViewModel, StateFlow y una interfaz visual ligera.

Estas decisiones buscan favorecer el uso eficiente de los recursos móviles.

## Limitaciones

- El almacenamiento actual se realiza en memoria.

- Los datos no se conservan cuando finaliza el proceso de la aplicación.

- No se implementó una API REST real.

- No se implementó persistencia mediante Room.

- No se realizaron mediciones cuantitativas de rendimiento o consumo de memoria.

## Documentación técnica

- [Diseño y arquitectura](docs/diseno-arquitectura.md)

- [Pruebas unitarias](docs/pruebas-unitarias.md)

- [Optimización de recursos](docs/optimizacion.md)

- [Evidencias del proyecto](docs/evidencias/)

## Autora

Zaida Mejía

Universidad Politécnica Salesiana.

Proyecto académico desarrollado para la asignatura de Aplicaciones Móviles.
