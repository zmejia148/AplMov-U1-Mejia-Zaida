

\# MesaYa - Diseño y arquitectura



\## 1. Información del proyecto



\- Universidad: Universidad Politécnica Salesiana

\- Estudiante: Zaida Mejía

\- Asignatura: Aplicaciones Móviles

\- Unidad 1: Arquitectura de aplicaciones móviles

\- Proyecto: MesaYa

\- Plataforma: Android

\- Lenguaje: Kotlin

\- Interfaz: Jetpack Compose

\- Patrón arquitectónico: MVVM



\## 2. Descripción del proyecto



MesaYa es una aplicación móvil nativa para Android

orientada a la gestión de reservas en restaurantes.

Permite consultar, crear y cancelar reservas mediante

una interfaz sencilla e intuitiva.



El proyecto aplica una arquitectura en capas para

separar la interfaz, las reglas de negocio y el acceso

a los datos, facilitando el mantenimiento, las pruebas

unitarias y la evolución futura de la aplicación.



\## 3. Requisitos funcionales



\### RF-01: Listar reservas



El sistema debe permitir al usuario visualizar las

reservas registradas, mostrando el restaurante, la

fecha, la hora y la cantidad de personas.



Criterios de aceptación:

\- Mostrar las reservas disponibles.

\- Actualizar la lista cuando se cree o cancele una reserva.

\- Informar al usuario cuando no existan reservas.



\### RF-02: Crear reservas



El sistema debe permitir registrar una reserva mediante

el ingreso del restaurante, la fecha, la hora y la

cantidad de personas.



Criterios de aceptación:

\- Validar que los campos obligatorios estén completos.

\- La fecha y hora deben ser futuras.

\- La cantidad de personas debe ser mayor que cero.

\- Incorporar la reserva válida a la lista.

\- Mostrar un mensaje cuando los datos sean incorrectos.



\### RF-03: Cancelar reservas



El sistema debe permitir cancelar una reserva existente,

siempre que falten más de dos horas para su realización.



Criterios de aceptación:

\- Permitir cancelar una reserva cuando falten más de dos horas.

\- Rechazar la cancelación cuando falten exactamente dos horas.

\- Rechazar la cancelación cuando falten menos de dos horas.

\- Actualizar la lista después de una cancelación exitosa.

\- Informar al usuario cuando la cancelación no esté permitida.



\## 4. Arquitectura en capas



La aplicación se organiza en tres capas:



\### Capa de presentación



Contiene la interfaz desarrollada con Jetpack Compose

y el ViewModel encargado de gestionar el estado de

la pantalla mediante StateFlow.



Responsabilidades:

\- Mostrar las reservas.

\- Recibir las acciones del usuario.

\- Mostrar mensajes de error y confirmación.

\- Observar los cambios del estado.



\### Capa de dominio



Contiene las entidades, los casos de uso y las

interfaces que definen las reglas de negocio.



Componentes:

\- Reserva.

\- ReservasRepository.

\- ListarReservas.

\- CrearReserva.

\- CancelarReserva.



Esta capa es independiente de Android y no utiliza

clases específicas de la plataforma.



\### Capa de datos



Implementa el acceso y la administración de las reservas

mediante un repositorio.



En esta primera versión se utilizará un repositorio

en memoria. La arquitectura permitirá incorporar

posteriormente almacenamiento local mediante Room

y comunicación remota mediante una API REST.



\## 5. Diagrama de arquitectura



```mermaid

flowchart TD

&#x20;   subgraph P\["Presentación"]

&#x20;       UI\["Interfaz Jetpack Compose"]

&#x20;       VM\["ReservasViewModel - StateFlow"]

&#x20;       UI -->|Acciones| VM

&#x20;       VM -->|Estado observable| UI

&#x20;   end



&#x20;   subgraph D\["Dominio"]

&#x20;       CU\["Casos de uso"]

&#x20;       E\["Entidad Reserva"]

&#x20;       R\["Interfaz ReservasRepository"]

&#x20;       CU --> E

&#x20;       CU --> R

&#x20;   end



&#x20;   subgraph DA\["Datos"]

&#x20;       RI\["Repositorio en memoria"]

&#x20;       DB\["Room - almacenamiento futuro"]

&#x20;       API\["API REST - servicio futuro"]

&#x20;       RI -.-> DB

&#x20;       RI -.-> API

&#x20;   end



&#x20;   VM --> CU

&#x20;   RI -.->|Implementa| R

```



\## 6. Justificación del patrón MVVM



Se seleccionó el patrón Modelo-Vista-VistaModelo

(MVVM) porque permite separar la interfaz de usuario

de la lógica de presentación y de las reglas de negocio.



La vista, desarrollada con Jetpack Compose, observa

el estado expuesto por el ViewModel mediante StateFlow

y se actualiza automáticamente cuando este cambia.



El ViewModel recibe las acciones del usuario y coordina

los casos de uso sin depender directamente de la vista.



Además, permite conservar el estado durante cambios

de configuración, como la rotación de la pantalla.



En comparación con MVC y MVP, MVVM facilita la gestión

del estado observable, reduce el acoplamiento y se

integra adecuadamente con Jetpack Compose.



\## 7. Flujo de datos



1\. El usuario realiza una acción desde la interfaz.

2\. La vista comunica la acción al ViewModel.

3\. El ViewModel ejecuta el caso de uso correspondiente.

4\. El caso de uso verifica las reglas de negocio.

5\. El repositorio consulta o modifica los datos.

6\. El resultado retorna al ViewModel.

7\. El ViewModel actualiza el estado mediante StateFlow.

8\. La interfaz observa el nuevo estado y se actualiza.



Este flujo mantiene una separación clara entre la

interfaz, las reglas de negocio y el acceso a los datos.



\## 8. Inyección de dependencias



Las dependencias se proporcionarán mediante el

constructor de las clases, evitando que estas creen

directamente los objetos que necesitan.



Esto permitirá sustituir el repositorio real por uno

simulado durante las pruebas unitarias y reducirá

el acoplamiento entre los componentes.



\## 9. Alcance y limitaciones



La primera versión de MesaYa utilizará datos en memoria.

No se implementará todavía una base de datos persistente

ni una conexión real con un servidor.



El estado podrá conservarse durante la rotación de

pantalla mediante el ViewModel, pero los datos en memoria

podrán perderse si el sistema termina el proceso.



Room y la API REST se consideran extensiones futuras

de la arquitectura.



\## 10. Referencias



\- Google. Guide to app architecture.

&#x20; https://developer.android.com/topic/architecture



\- Google. ViewModel overview.

&#x20; https://developer.android.com/topic/libraries/architecture/viewmodel



\- Google. Dependency injection in Android.

&#x20; https://developer.android.com/training/dependency-injection



\- Martin, R. C. (2017). Clean Architecture.

&#x20; Prentice Hall.

&#x20; 

