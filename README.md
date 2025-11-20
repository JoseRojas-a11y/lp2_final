# Sistema de Gestión de Inventario (lp2_final)

Backend en Java (Spring Boot) para mantenimiento y gestión del inventario de una empresa de venta de productos estilo Amazon, con comunicación en tiempo real vía WebSockets (STOMP). Se aplican principios SOLID y varios patrones de diseño (Strategy, Command, Publisher) para facilitar extensibilidad y mantenimiento.

## Tecnologías
- Java 17
- Spring Boot 3 (Web, WebSocket, Data JPA, Validation, Actuator)
- MySQL 8 (Base de datos)
- STOMP sobre WebSocket / SockJS

## Arquitectura y Patrones
- `Strategy`: Evaluación de alertas de reorden (`ReorderStrategy`).
- `Command + CommandBus`: Encapsula operaciones de inventario y permite ejecución asíncrona.
- `Publisher (DomainEventPublisher)`: Publica eventos de dominio hacia los clientes por `/topic/inventory.events`.
- Separación CQRS ligera: Servicios de comandos (`InventoryService`) y consultas (`ProductQueryService`).
- Principios SOLID: Interfaces segregadas, inversión de dependencias con inyección, responsabilidad única por capa.

## Endpoints WebSocket (STOMP)
Conectar al endpoint: `ws://localhost:8080/ws` (o SockJS fallback) y usar el prefix de aplicación `/app`.

Suscribirse a: `/topic/inventory.events` para recibir eventos JSON.

Enviar mensajes:
1. Crear producto: destino `/app/inventory.create`
```json
{
	"sku": "SKU-001",
	"name": "Producto demo",
	"description": "Descripción opcional",
	"location": "ALM-A1",
	"initialQuantity": 50,
	"minStock": 10
}
```
2. Ajustar stock: destino `/app/inventory.adjust`
```json
{
	"sku": "SKU-001",
	"delta": -5,
	"reason": "Venta"
}
```
3. Actualizar stock mínimo: destino `/app/inventory.setmin`
```json
{
	"sku": "SKU-001",
	"minStock": 20
}
```

Eventos recibidos (ejemplo):
```json
{
	"type": "STOCK_ADJUSTED",
	"sku": "SKU-001",
	"name": "Producto demo",
	"quantity": 45,
	"minStock": 10,
	"message": "Venta",
	"timestamp": "2025-11-17T12:34:56.789Z"
}
```

## Endpoint REST (consulta inicial)
- `GET http://localhost:8080/api/products` devuelve lista de productos.

## Ejecución local
### Requisitos
- JDK 17
- Maven 3.9+
- MySQL 8 (servidor en `localhost:3306`) y un usuario con permisos sobre la BD.

### Configuración MySQL
1. Crear base de datos y usuario (ejemplo):
```sql
CREATE DATABASE inventorydb CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
CREATE USER 'inventory'@'%' IDENTIFIED BY 'inventory_pwd';
GRANT ALL PRIVILEGES ON inventorydb.* TO 'inventory'@'%';
FLUSH PRIVILEGES;
```

2. Variables de entorno (PowerShell) para este proyecto/sesión:
```powershell
$env:DB_HOST = "localhost"
$env:DB_PORT = "3306"
$env:DB_NAME = "inventorydb"
$env:DB_USER = "inventory"
$env:DB_PASSWORD = "inventory_pwd"
```

### Comandos
```powershell
mvn clean package
mvn spring-boot:run
```

### Ejecutar sin Maven instalado (Wrapper)
```powershell
./mvnw clean package
./mvnw spring-boot:run
```

### Ejecutar directamente el .jar
Tras empaquetar:
```powershell
java -jar target/lp2-final-0.0.1-SNAPSHOT.jar
```

## Uso en Apache NetBeans
1. Abrir NetBeans > File > Open Project y seleccionar la carpeta del proyecto (contiene `pom.xml`).
2. NetBeans detectará automáticamente el proyecto Maven (el wrapper permite construir incluso si no hay Maven global instalado).
3. Para ejecutar: botón Run Project (usa `spring-boot:run`) o crear configuración personalizada para ejecutar la clase `com.company.inventory.Lp2FinalApplication`.
4. Para depurar: colocar breakpoints y presionar Debug Project. Spring Boot iniciará en modo depuración.
5. Limpiar y construir: menú Run > Clean and Build Project (equivale a `mvn clean package`).

### Clase principal
La clase `Lp2FinalApplication` contiene el método `main` que levanta el servidor embebido (Tomcat) al ejecutarse directamente desde NetBeans o desde línea de comandos.

La aplicación se conectará a MySQL usando:
`jdbc:mysql://$env:DB_HOST:$env:DB_PORT/$env:DB_NAME?createDatabaseIfNotExist=true...`


## Ampliaciones futuras (ideas)
- Autenticación y autorización para operaciones críticas.
- Estrategias múltiples de reorden (ML, pronósticos) usando el mismo `ReorderStrategy`.
- Persistencia de eventos para auditoría.
- Integración con colas (RabbitMQ/Kafka) reemplazando `WebSocketDomainEventPublisher`.
- Tests unitarios y de integración (no incluidos por brevedad).

## Notas
Este proyecto es un esqueleto inicial para ampliar en un entorno de producción (logs, seguridad, escalabilidad, etc.).

