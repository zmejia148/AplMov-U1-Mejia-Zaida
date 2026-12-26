

\# MesaYa - Pruebas unitarias



\## 1. Objetivo



Verificar el funcionamiento de las reglas de negocio de MesaYa mediante pruebas unitarias independientes de la interfaz gráfica, el sistema operativo Android y los mecanismos de almacenamiento.



\## 2. Herramientas utilizadas



\- Kotlin.

\- JUnit.

\- Gradle 9.6.0.

\- Android Studio.

\- Fake Repository.

\- JVM para la ejecución de pruebas locales.



\## 3. Estrategia de pruebas



Se implementó un repositorio falso denominado FakeReservasRepository, que cumple el contrato definido por la interfaz ReservasRepository.



Este repositorio permite controlar los datos de entrada, almacenar reservas temporalmente y comprobar los resultados de los casos de uso sin depender de una base de datos o un servicio remoto.



Para las operaciones relacionadas con fechas y horas se utilizó una referencia temporal fija, evitando que los resultados dependan del momento de ejecución.



\## 4. Casos de prueba



| ID | Caso de prueba | Resultado esperado | Estado |

|---|---|---|---|

| CP-01 | Listar reservas desordenadas | Orden cronológico correcto | Aprobado |

| CP-02 | Crear reserva válida | Reserva registrada | Aprobado |

| CP-03 | Crear reserva con cero personas | Operación rechazada | Aprobado |

| CP-04 | Crear reserva con fecha pasada | Operación rechazada | Aprobado |

| CP-05 | Cancelar con 2 horas y 1 minuto | Cancelación permitida | Aprobado |

| CP-06 | Cancelar con 1 hora y 59 minutos | Cancelación rechazada | Aprobado |

| CP-07 | Cancelar con exactamente 2 horas | Cancelación rechazada | Aprobado |

| CP-08 | Cancelar reserva inexistente | Operación rechazada | Aprobado |



\## 5. Resultados obtenidos



La ejecución inicial de las pruebas se realizó el 26 de diciembre de 2026 mediante la tarea testDebugUnitTest de Gradle.



\- Pruebas específicas de MesaYa: 8.

\- Prueba de ejemplo de Android Studio: 1.

\- Total de pruebas ejecutadas: 9.

\- Pruebas aprobadas: 9.

\- Pruebas fallidas: 0.

\- Pruebas omitidas: 0.

\- Tasa de éxito: 100 %.

\- Duración reportada de las pruebas: 0,947 segundos.

\- Resultado de Gradle: BUILD SUCCESSFUL.



\## 6. Análisis de resultados



Los resultados obtenidos evidencian que los casos de uso evaluados cumplen las reglas de negocio definidas para MesaYa.



La cancelación de reservas se verificó mediante valores límite, comprobando que únicamente se permite cuando faltan más de dos horas para la fecha y hora programadas.



También se comprobó que las reservas con datos inválidos no modifican el estado del repositorio y que el listado presenta las reservas en orden cronológico.



La utilización de un Fake Repository demuestra que la capa de dominio puede probarse de manera aislada gracias a la inversión de dependencias y la separación de responsabilidades.



\## 7. Reproducibilidad



Desde la raíz del proyecto, ejecutar en PowerShell:



&#x20;   .\\gradlew.bat :app:testDebugUnitTest



El informe HTML se genera en:



&#x20;   app/build/reports/tests/testDebugUnitTest/index.html



Las evidencias de ejecución se encuentran en la carpeta docs/evidencias.



\## 8. Limitaciones



Las pruebas unitarias realizadas evalúan principalmente los casos de uso del dominio. No sustituyen las pruebas de interfaz gráfica, integración, rendimiento o persistencia.



El porcentaje de éxito obtenido corresponde a los casos ejecutados y no representa un porcentaje de cobertura del código ni garantiza la ausencia total de defectos.



\## 9. Conclusión



Las pruebas unitarias permitieron verificar las funcionalidades principales y los escenarios negativos de MesaYa, superando el mínimo solicitado en la actividad.



La arquitectura implementada facilita la evaluación independiente de las reglas de negocio, mejora la mantenibilidad y permite incorporar nuevas implementaciones del repositorio sin modificar los casos de uso existentes.



