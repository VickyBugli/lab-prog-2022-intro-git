# Concurrencia en Java 

## Introducción a Semáforos 

Los **semáforos** son un mecanismo de sincronización que se encuentran en el paquete 'java.util.concurrent'. Son empleados para **controlar el acceso a recursos limitados o a secciones críticas** de código en un entorno concurrente. Un semáforo mantiene un contador interno que representa el número de permisos disponibles. Cuando un hilo desea acceder a un recurso, "adquiere" un permiso del semáforo decrementando su contador. En caso de no haber permisos disponibles, el hilo se bloquea hasta que otro hilo libere el permiso solicitado. 