```mermaid
sequenceDiagram
    Cliente-->>Servidor: Llamando al puerto 4444
    Servidor -->>Servidor: Conexión aceptada
    Cliente-->>Servidor: Enviando mensaje ("Hola")
    Servidor-->>Servidor: Recibiendo mensaje ("Hola")
    Servidor->>Cliente: Enviando mensaje eco ("Hola")
    Cliente ->> Cliente: Mostrando mensaje eco ("Hola")
```

```mermaid
flowchart TD
    A[Inicio bucle while] --> B{¿str != null?}
    B -- Sí --> C[salida.println]
    C --> D{¿str == 'Adios'?}
    D -- No --> A
    D -- Sí --> E[Cerrar Socket]
    B -- No --> E
```
```mermaid
classDiagram
    Thread <|-- Worker
    class Worker {
        -Socket socketCliente
        +Worker(Socket)
        +run() void
    }
```
```mermaid
stateDiagram-v2
    [*] --> Nuevo
    Nuevo --> Ejecutable : start()
    Ejecutable --> Bloqueado : readLine() esperando datos
    Bloqueado --> Ejecutable : Llegan datos del cliente
    Ejecutable --> Terminado : Sale del run()
    Terminado --> [*]
```
```mermaid
erDiagram
    USUARIO ||--o{ MENSAJE : envia
    USUARIO {
        int id PK
        string nombre
    }
    MENSAJE {
        int id PK
        string contenido
        int usuario_id FK
    }
```