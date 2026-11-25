# DAM-PSP

Repositorio de prácticas de **Programación de Servicios y Procesos (PSP)** del ciclo de Desarrollo de Aplicaciones Multiplataforma. Reúne ejercicios independientes para aprender creación de procesos, programación concurrente con hilos y comunicación entre aplicaciones mediante sockets TCP.

## Requisitos

- JDK 25
- Apache Maven

El proyecto no declara dependencias externas. La versión de Java se configura en `pom.xml`.

## Compilar

Desde la raíz del proyecto:

```bash
mvn clean package
```

Las clases compiladas quedan en `target/classes`. También se pueden ejecutar las clases principales desde IntelliJ IDEA o desde una terminal:

```bash
java -cp target/classes RA2.Practica2.Carrera
```

## Contenido

Los ejercicios están organizados por resultados de aprendizaje (`RA`) y práctica:

| Ruta | Contenido |
|---|---|
| `RA1/Practica1` | Comunicación entre un proceso padre y uno hijo. El hijo lee un fichero y devuelve su contenido invertido; el padre guarda el resultado en otro fichero. |
| `RA2/Practica1` | Dos hilos independientes realizan una suma y una resta. |
| `RA2/Practica2` | Carrera de caracoles: varios hilos avanzan aleatoriamente y compiten por llegar a la meta. |
| `RA2/IG` | Ejemplo productor-consumidor con una lista compartida de capacidad limitada, `wait()` y `notifyAll()`. |
| `RA2/Practica3` | Simulación de camareros, cocineros y clientes que comparten una ventanilla para gestionar comandas y platos. |
| `RA2/Practica4` | Simulación concurrente de un juego: hilos actualizan vida, puntos y posición, mientras otro renderiza el estado. |
| `RA2/Examen` | Simulación de vehículos y una ambulancia que interactúan con un cruce compartido. |
| `RA3/Socket` | Cliente y servidor TCP de eco, que devuelve los mensajes recibidos. |
| `RA3/SocketMultihilo` | Variante didáctica del servidor de eco que intenta atender conexiones mediante hilos. |
| `RA3/SocketOperaciones` | Cliente y servidor TCP para enviar operaciones de suma o resta y recibir su resultado. |

Cada carpeta contiene un ejercicio autónomo; no existe una única aplicación que los ejecute todos.

## Ejecutar los ejemplos de sockets

Primero compila el proyecto. Después, abre **dos terminales** desde la raíz del repositorio. Inicia el servidor en una y el cliente en la otra:

```bash
java -cp target/classes RA3.Socket.BasicServer
java -cp target/classes RA3.Socket.BasicClient
```

Para probar el servidor de operaciones, usa en su lugar:

```bash
java -cp target/classes RA3.SocketOperaciones.Servidor
java -cp target/classes RA3.SocketOperaciones.Cliente
```

Los clientes se conectan a `localhost:4444`; ejecuta solo un servidor a la vez porque comparten ese puerto. En los ejemplos de eco, escribe `Adios` para terminar la conversación. En el cliente de operaciones puedes introducir expresiones como `3+4` o `5-3`, y `Adios` para cerrar.

## Notas

- Las prácticas con bucles de trabajo continuo (por ejemplo, productor-consumidor, camareros/cocineros y vehículos) pueden seguir ejecutándose hasta que se detenga el proceso, normalmente con `Ctrl+C`.
- `RA1/Practica1/ClasePadre` recibe como argumentos el fichero de entrada y el fichero donde guardar la respuesta. Su proceso hijo necesita poder localizarse en el classpath al ejecutarse.
- Los ejercicios son ejemplos educativos y no están planteados como servicios listos para producción.
