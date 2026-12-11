# W4 · Proyecto base: API REST de pedidos

Proyecto de partida del laboratorio **W4** de la UT6. Ya tiene hecha la parte de **UT4 y UT5**:

- la entidad `Pedido`, el `enum Estado` y el repositorio;
- los DTO `PedidoRequest` y `PedidoResponse`;
- las excepciones `PedidoNotFoundException` (`404`) y `TransicionInvalidaException` (`409`);
- el servicio y el controlador REST `/api/v1/pedidos`;
- H2 por defecto y el perfil `postgres` (`application-postgres.properties` + `compose.yaml`);
- la colección de Bruno en `bruno/`.

Ya trae las dependencias de WebSocket en el `pom.xml`. **Lo que añades tú en el laboratorio:** el evento, publicarlo en el servicio (busca los `TODO W4`), la configuración STOMP, el notificador y el panel `static/index.html`.

## Arrancar

```bash
mvn spring-boot:run
```

Comprueba con Bruno que la API funciona: `POST /api/v1/pedidos` → `201`, `GET /api/v1/pedidos` lo lista.

Con PostgreSQL: `docker compose up -d` y `mvn spring-boot:run -Dspring-boot.run.profiles=postgres`.
