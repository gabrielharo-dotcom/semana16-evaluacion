# Sistema de Reservas — Arquitectura de Microservicios

**Evaluación N° 04 — Desarrollo de Aplicaciones Web** · Módulo 4: Sistema de Reservas.

Plataforma de reservas de servicios construida con Spring Boot y Spring Cloud.
Permite registrar clientes, administrar los servicios reservables y gestionar
reservas (reservar, confirmar, consultar historial). Implementa descubrimiento de
servicios, configuración centralizada, resiliencia, observabilidad y despliegue
con Docker.

## Arquitectura

```
                          ┌──────────────────┐
                          │   API Gateway    │  :8080  (único punto de entrada)
                          │  Spring Cloud GW  │
                          └────────┬─────────┘
                                   │  lb:// (balanceo vía Eureka)
        ┌──────────────────────────┼───────────────────────────┐
        ▼                          ▼                            ▼
┌───────────────┐        ┌───────────────┐            ┌────────────────┐
│cliente-service│        │servicio-service│           │ reserva-service │
│    :8081      │        │    :8082      │            │    :8084        │
│ bd_cliente_dev│        │ bd_servicio_dev│           │ bd_reserva_dev  │
└───────────────┘        └───────────────┘            └───────┬────────┘
        ▲                          ▲                          │
        │   Feign + Resilience4j   │  Feign + Resilience4j     │
        └── reserva → cliente ─────┴── reserva → servicio ─────┘
             (CircuitBreaker+Retry)     (CircuitBreaker+Bulkhead)

   ┌────────────────┐         ┌────────────────┐
   │ config-server  │ :8888   │ eureka-server  │ :8761
   │ (native/local) │         │ (registro)     │
   └────────────────┘         └────────────────┘
```

## Requisitos técnicos cubiertos (rúbrica)

| Requisito | Implementación |
|-----------|----------------|
| **Arquitectura** | 6 proyectos Spring Boot: config-server, eureka-server, gateway-service, cliente-service, servicio-service, reserva-service |
| **Service Discovery** | Eureka Server; todos los servicios se registran y descubren; el Gateway balancea con `lb://<nombre-servicio>` |
| **API Gateway** | Spring Cloud Gateway enruta `/api/clientes/**`, `/api/servicios/**`, `/api/reservas/**` |
| **Config Centralizada** | Spring Cloud Config Server (perfil `native`) externaliza puerto, nombre, conexión a BD y mensaje personalizado |
| **Resiliencia** | Resilience4j: Circuit Breaker + Retry (cliente) y Circuit Breaker + Bulkhead (servicio); fallback con mensaje alternativo |
| **Observabilidad** | Spring Boot Actuator: `/actuator/health`, `/actuator/info`, `/actuator/metrics` + logs de operaciones |
| **Persistencia** | Una base de datos MySQL por microservicio (sin compartir tablas) |
| **Docker** | Un `Dockerfile` por proyecto (multi-stage) |
| **Docker Compose** | `docker-compose.yml` levanta todo: config, eureka, gateway, microservicios y bases de datos |
| **Pruebas** | Colección Postman en `postman/` |

## Puertos

| Servicio          | Puerto | Base de datos    |
|-------------------|--------|------------------|
| config-server     | 8888   | —                |
| eureka-server     | 8761   | —                |
| gateway-service   | 8080   | —                |
| cliente-service   | 8081   | bd_cliente_dev   |
| servicio-service  | 8082   | bd_servicio_dev  |
| reserva-service   | 8084   | bd_reserva_dev   |

---

## Cómo ejecutar

### Opción A — Docker Compose (recomendado)

Requiere Docker Desktop. Levanta **todo** (incluidas las 3 bases MySQL) con un comando:

```bash
docker compose up --build
```

- Eureka: http://localhost:8761 (deben aparecer los 3 microservicios + gateway)
- Gateway: http://localhost:8080/api/servicios
- Las bases de datos se crean solas; para cargar datos de ejemplo, ejecuta
  `database-setup.sql` contra cada MySQL (puertos host 3307/3308/3309) o deja que
  Hibernate cree las tablas y usa Postman para poblarlas.

Para detener: `docker compose down` (agrega `-v` para borrar también los datos).

### Opción B — Local (IntelliJ)

Requiere MySQL en `localhost:3306` (root sin contraseña). Ejecuta primero el script
`database-setup.sql`. Arranca los proyectos en este orden:

1. config-server (8888)
2. eureka-server (8761)
3. cliente-service (8081)
4. servicio-service (8082)
5. reserva-service (8084)
6. gateway-service (8080)

## Endpoints (vía Gateway :8080)

```
# Clientes
GET    /api/clientes
POST   /api/clientes
GET    /api/clientes/{id}
PUT    /api/clientes/{id}
DELETE /api/clientes/{id}

# Servicios
GET    /api/servicios
POST   /api/servicios
GET    /api/servicios/{id}
PUT    /api/servicios/{id}
DELETE /api/servicios/{id}

# Reservas
GET    /api/reservas               # historial
POST   /api/reservas               # reservar  { clienteId, servicioId, cantidad }
GET    /api/reservas/{id}
PUT    /api/reservas/{id}/estado   # confirmar { "estado": "CONFIRMADA" }
```

## Probar la resiliencia (Circuit Breaker)

1. Con todo arriba, crea/consulta reservas: la respuesta incluye los datos del
   cliente y del servicio (traídos por Feign).
2. Detén **servicio-service** (o **cliente-service**).
3. Vuelve a consultar `GET /api/reservas`: la reserva responde igual, pero el
   servicio/cliente llega con el mensaje de fallback
   *"Servicio temporal no disponible"* / *"Cliente temporal no disponible"*.
   Tras varios fallos el circuito se abre.

## Observabilidad

Cada microservicio expone (Actuator):

```
http://localhost:8084/actuator/health    # estado + componentes (db, eureka, config)
http://localhost:8084/actuator/info       # nombre, descripción y versión de la app
http://localhost:8084/actuator/metrics    # métricas del servicio
```

reserva-service registra logs de las operaciones principales (registrar reserva,
cambio de estado, llamadas a los otros servicios y activación de fallbacks).

## Entregables

- [x] Proyecto completo (este repositorio)
- [x] Dockerfiles (uno por proyecto)
- [x] docker-compose.yml
- [x] Script SQL (`database-setup.sql`)
- [x] Colección Postman (`postman/Sistema-Reservas.postman_collection.json`)
- [ ] Repositorio GitHub (subir este proyecto)
- [ ] Capturas de funcionamiento (ver guía de la entrega)
