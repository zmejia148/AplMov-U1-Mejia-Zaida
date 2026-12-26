# MesaYa - Optimización de recursos móviles

## 1. Restricción identificada

Una de las principales restricciones de los dispositivos móviles es la disponibilidad limitada de memoria RAM, especialmente en equipos de gama baja o con múltiples aplicaciones ejecutándose simultáneamente.

En MesaYa, esta restricción puede afectar la visualización del listado de reservas, la conservación del estado y la capacidad de respuesta de la interfaz gráfica.

## 2. Estrategias de optimización implementadas

### 2.1. Renderizado eficiente mediante LazyColumn

Se utilizó el componente LazyColumn de Jetpack Compose para presentar las reservas.

Este componente permite componer los elementos visibles y los necesarios alrededor de ellos, evitando generar simultáneamente todos los elementos de una lista extensa.

Esta decisión favorece la gestión de recursos durante el desplazamiento por el listado.

### 2.2. Gestión del estado mediante ViewModel

El ViewModel mantiene el estado de las reservas durante los cambios de configuración del dispositivo, como la rotación de pantalla.

Esto evita la necesidad de reconstruir el estado del negocio cada vez que se recrea la actividad.

### 2.3. Estado observable mediante StateFlow

StateFlow permite comunicar los cambios del estado desde el ViewModel hacia la interfaz gráfica.

La presentación observa el estado y actualiza los componentes correspondientes, sin depender directamente del repositorio.

### 2.4. Repositorio en memoria

Para el alcance académico del prototipo se implementó un repositorio en memoria.

Esta decisión evita operaciones de acceso a disco y solicitudes de red durante las operaciones de consulta, creación y cancelación.

Sin embargo, el consumo de memoria aumenta conforme se almacenan más reservas.

### 2.5. Diseño visual ligero

La interfaz utiliza componentes nativos de Jetpack Compose, colores sólidos, textos y tarjetas.

Se evitó incorporar imágenes de gran tamaño, animaciones complejas y recursos multimedia innecesarios.

## 3. Relación con los contenidos de la Unidad 1

Las decisiones adoptadas se relacionan con las restricciones del ecosistema móvil estudiadas en la clase 1, especialmente la memoria, el procesamiento, la autonomía y la diversidad de dispositivos.

También se relacionan con los contenidos de la clase 5 sobre persistencia, conectividad y estrategias de almacenamiento local.

La implementación actual permite utilizar las funcionalidades del prototipo sin conexión a Internet, aunque no constituye una arquitectura offline-first completa.

## 4. Limitaciones

El almacenamiento en memoria no garantiza la conservación de las reservas cuando finaliza el proceso de la aplicación.

Tampoco se realizaron mediciones cuantitativas mediante herramientas de perfilado, por lo que no es posible afirmar una reducción específica del consumo de memoria, batería o procesamiento.

Las optimizaciones descritas corresponden a decisiones de diseño e implementación orientadas al uso eficiente de los recursos.

## 5. Propuestas de mejora

- Implementar persistencia local mediante Room.

- Incorporar consultas paginadas para grandes cantidades de reservas.

- Implementar una estrategia offline-first con sincronización remota.

- Utilizar Android Studio Profiler para medir el consumo de memoria y CPU.

- Evaluar el comportamiento en dispositivos con diferentes capacidades.

- Incorporar observación del estado vinculada al ciclo de vida de la interfaz.

## 6. Conclusión

MesaYa incorpora decisiones arquitectónicas y de presentación orientadas a reducir operaciones innecesarias y gestionar adecuadamente los recursos del dispositivo.

La separación en capas permite incorporar mecanismos de persistencia y nuevas estrategias de optimización sin modificar directamente las reglas de negocio del dominio.
