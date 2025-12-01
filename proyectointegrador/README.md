## Este proyecto es un sistema de ticketing para un laboratorio de cómputo. La idea es poder registrar estudiantes, equipos y reportar problemas (incidencias) que ocurren en los equipos del laboratorio. 

## Primero está la clase Usuario, que es como la base, de ahí heredan dos clases, Estudiante y Tecnico. El estudiante es quien reporta los problemas y tiene su matrícula. El técnico tiene un ID y una especialidad (hardware, software o red),en el sistema ya vienen tres técnicos creados por defecto, diferentes para cda problema.

## Luego está la clase Equipo, que guarda los datos de cada computadora del laboratorio, como el código, la ubicación y una descripcióny las incidencias siempre van ligadas a un equipo.

## La clase Incidencia es donde se guarda todo lo relacionado con un problema reportado: quién lo reportó, qué equipo falló, qué tipo de problema fue, el estado (abierta, en progreso o concluida), el técnico asignado y un historial con las acciones realizadas, cada que se crea una incidencia nueva, el sistema automáticamente le asigna el técnico según el tipo de problema.

## La clase que controla todo es Laboratorio, que se encarga de guardar las listas de estudiantes, técnicos, equipos e incidencias. Ahí están los métodos para registrar estudiantes y equipos, crear incidencias, asignar técnicos, cambiar el estado de la incidencia y mostrar el reporte

## Por último está el main se puede registrar estudiantes, equipos, crear incidencias, verlas o cambiar su estado, y llama a laboratorio

