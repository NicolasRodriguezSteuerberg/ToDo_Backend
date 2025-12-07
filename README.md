# ToDo App — Arquitectura Hexagonal
Este proyecto es una aplicación `ToDo` implementada siguiendo la **arquitectura hexagonal**.
El objetivo principal del proyecto es aprender, practicar y demostrar cómo organizar una aplicación real con esta arquitectura, manteniendo el dominio totalmente desacoplado del framework y de la infraestructura.

## Objetivos del proyecto
El fin de este proyecto es **aprender arquitectura hexagonal**, no crear un gestor avanzado de tareas.
Esto permite practicar:
- Separación estricta de responsabilidades
- Uso correcto de ports y adapters
- Construcción de casos de uso bien definidos
- Independencia del framework

## Funcionalidades
La aplicación permite:
- Crear tarea
- Listar tareas
- Obtener una tarea por id
- Modificar tarea
- Marcar tarea como completada
- Desmarcar el completado de la tarea
- Eliminar una tarea

## Arquitectura
Está dividida en tres capas:
- **Domain**: 
  Contiene la lógica del negocio pura (modelos, reglas, ports). Libre de tecnologías externas
- **Application**: Contiene los casos de uso y la lógica de orquetación. Coordina el dominio con la infraestructura mediante los puertos.
- **Infrastructure**: Implementa los **adapters** que conectan la aplicación con el exterior.
  - Adapters de entrada (controllers, exceptions)
  - Adapters de salida (entidades, repositorios)

## Mejoras futuras
- Crear tests para el comprobamiento de lógica
- Crear documentación con Swagger/OpenAPI
- Añadir autenticación