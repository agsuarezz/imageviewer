# Image Viewer
Este proyecto mezcla el patrón MVC con la Arquitectura Presenter para obtener un visor de imágenes funcional mediante botones o deslizamiento del ratón.

## SlideShowCommand
Se ha incorporado la capacidad de reproducción automática mediante el desarrollo del comando SlideshowCommand. Esta funcionalidad permite al usuario visualizar la colección de imágenes de forma secuencial sin intervención manual.

### Detalles de implementación
- Control Temporal: La clase utiliza el Timer provisto por Swing para gestionar los intervalos entre cambios de imagen.
- Lógica del Timer: El comando actúa como un interruptor (toggle). Al ejecutarse, verifica si el temporizador ya está activo para detenerlo o activarlo según corresponda.

## Mejora de la Interfaz de Usuario (UI)
Se ha realizado un rediseño de la interfaz utilizando colores y botones con una estética más elegante y de mayor contraste para garantizar una apariencia profesional.
