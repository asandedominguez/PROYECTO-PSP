## Protocolo del proyecto - Adrián Sande Domínguez

### TRANSPORTE, PUERTO, CODIFICACIÓN:

1. Protocolo de transporte -> TCP
2. Puerto -> 9090
3. Codificación -> UTF-8

### ORDEN Y FINALIZACIÓN DEL PROGRAMA:

Primero se inicia el servidor, y posteriormente el cliente/clientes. Si todos los clientes terminan sus operaciones el servidor se quedará esperando a que acceda otro, pero seguirá activo. Solo se cierra la sesión desde el servidor.

### TABLA DE COMANDOS:

|  Comando   | Formato    | Respuesta     | Errores |
| --- | --- | --- | --- |
| SUMA  | SUMA 3 4    | 7            |         |
| RESTA  | RESTA 3 4    | -1            |         |
| MULT  | MULT 3 4     | 12            |         |
| DIV  | DIV 6 2    | 3          |         |
| ANS  | ANS   | DIV 6 2 -> 3           |         |
| HISTORIAL  | HISTORIAL    | SUMA 3 4 -> 7           RESTA 3 4 -> -1 .... |         |
| ADIOS  | ADIOS    | ¡Hasta la próxima!            |         |

### CÓDIGOS DE ERROR:

### ESTADO:

### DIGRAMA DE SECUENCIA:

### EJEMPLO DE SESIÓN: