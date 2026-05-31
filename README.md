# gateway-ticket - API Gateway

API Gateway del ecosistema **Ticket Blockchain Portal**. Construido con Spring Cloud Gateway en Kotlin, actua como punto de entrada unico para todos los microservicios, manejando enrutamiento, CORS, y seguridad centralizada.

## Stack Tecnologico

| Tecnologia | Version | Uso |
|------------|---------|-----|
| Kotlin | 1.9.x | Lenguaje principal |
| Spring Boot | 3.x | Framework base |
| Spring Cloud Gateway | 4.x | API Gateway / Enrutamiento |
| Spring Security | 6.x | OAuth2 Resource Server |
| Gradle | 8.x | Build tool |

## Arquitectura

```
src/main/kotlin/com/gateway/ticket/
├── TicketApplication.kt       # Punto de entrada
├── config/
│   ├── CorsConfig.kt          # Configuracion CORS global
│   ├── RouteConfig.kt         # Definicion de rutas a microservicios
│   └── SecurityConfig.kt      # Seguridad OAuth2 JWT
└── resources/
    ├── application.yaml       # Configuracion principal
    └── application-docker.yaml # Configuracion para Docker
```

## Enrutamiento

El gateway expone las rutas `v1/` hacia los microservicios:

| Ruta | Microservicio | Puerto por defecto |
|------|--------------|-------------------|
| `/v1/ms-ticket-user/**` | ms-ticket-user | 8380 |
| `/v1/ms-ticket-management/**` | ms-ticket-management | 8280 |
| `/v1/ms-ticket-payment/**` | ms-ticket-payment | 8182 |
| `/v1/ms-ticket-cripto/**` | ms-ticket-cripto | 8183 |

## Requisitos

- JDK 17+
- Gradle 8.x (o usar el wrapper `./gradlew`)
- Keycloak (para autenticacion)
- Microservicios del ecosistema corriendo

## Variables de Entorno

Crear un archivo `.env` en la raiz del proyecto:

```env
# Puerto del servidor
PORT=8180

# Keycloak
KEYCLOAK_URL=http://localhost:8080
KEYCLOAK_REALM=Ticket

# URIs de microservicios
MS_TICKET_USER_URI=http://localhost:8380
MS_TICKET_MANAGEMENT_URI=http://localhost:8280
MS_TICKET_PAYMENT_URI=http://localhost:8182
MS_TICKET_CRIPTO_URI=http://localhost:8183

# CORS
CORS_ALLOWED_ORIGIN_PATTERNS=http://localhost:*
CORS_ALLOWED_METHODS=GET,POST,PUT,PATCH,DELETE,OPTIONS
CORS_ALLOWED_HEADERS=*
CORS_EXPOSED_HEADERS=Authorization,Content-Disposition
CORS_ALLOW_CREDENTIALS=true
CORS_MAX_AGE_SECONDS=3600
```

## Instalacion y Ejecucion

```bash
# Compilar
./gradlew build

# Ejecutar
./gradlew bootRun

# Ejecutar con perfil Docker
./gradlew bootRun --args='--spring.profiles.active=docker'
```

## Scripts Disponibles

| Comando | Descripcion |
|---------|-------------|
| `./gradlew build` | Compila y ejecuta tests |
| `./gradlew bootRun` | Inicia el servidor |
| `./gradlew test` | Ejecuta tests |
| `./gradlew lint` | Ejecuta linter (detekt) |
