# Concurrencia en Java 

## Introducción a Semáforos 

Los **semáforos** son un mecanismo de sincronización que se encuentran en el paquete 'java.util.concurrent'. Son empleados para **controlar el acceso a recursos limitados o a secciones críticas** de código en un entorno concurrente. Un semáforo mantiene un contador interno que representa el número de permisos disponibles. Cuando un hilo desea acceder a un recurso, "adquiere" un permiso del semáforo decrementando su contador. En caso de no haber permisos disponibles, el hilo se bloquea hasta que otro hilo libere el permiso solicitado. 

## Guía de uso 

*   **La importación necesaria es:**
    *   `import java.util.concurrent.Semaphore;`

*   **Los métodos fundamentales son:**
    *   **Constructor:** `Semaphore(int permits)`
        *   Se utiliza para **crear una nueva instancia** del semáforo.
        *   `permits` corresponde a la **cantidad de permisos** que el semáforo tiene disponibles.
        *   Determina **cuántos hilos pueden acceder simultáneamente** a un recurso compartido.
    *   **`acquire()`:**
        *   Se utiliza para **obtener un permiso** del semáforo.
        *   Es una operación **bloqueante**.
        *   Si hay al menos un permiso disponible, el hilo lo "adquiere" (el contador de permisos se decrementa) y continúa.
        *   Si no hay permisos, el hilo se queda **en espera** hasta que otro hilo realice un `release()`.
    *   **`release()`:**
        *   Se utiliza para **liberar un permiso** al semáforo.
        *   **Incrementa el número de permisos disponibles**.
    *   **`tryAcquire()`:**
        *   Este método intenta adquirir un permiso **sin bloquear** al hilo en ejecución.
        *   Si hay permisos, lo adquiere y **devuelve `true`**.
        *   Caso contrario, **devuelve `false`**.

