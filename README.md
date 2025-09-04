# Inditex Prices API

API REST para consultar precios de productos de Inditex. Implementada con **Spring Boot 3.3** y **Java 21**, con
seguridad basada en **API Key**.

- Soporte OpenAPI/Swagger (springdoc)
- Manejo de zonas horarias: si no se indica zona, se asume Europe/Madrid
- Validaciones y manejo rico de errores (ControllerAdvice con respuestas estandarizadas)
- Lógica determinista para empates de prioridad
- mvnw script que intentará usar `mvn` si está en PATH, o descargará una copia de Maven localmente

---

## Tecnologías

- Java 21
- Spring Boot 3.3
- Spring Security (API Key)
- Spring Data JPA
- H2 Database (runtime)
- Springdoc OpenAPI (Swagger UI)
- Maven
- Docker

---

## Docker construir y ejecutar:

```bash
docker build -t inditex-prices .
docker run -p 8080:8080 inditex-prices
```

## Ejecutar

Unix/Linux/macOS:

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

Windows:

```cmd
mvnw.cmd spring-boot:run
```

Si `./mvnw` falla porque no existe `mvn` y no tiene `curl`/`wget`, instale Maven
siguiendo https://maven.apache.org/install.html

## Swagger / OpenAPI

Una vez arrancada la aplicación, puede acceder a Swagger UI en:
`http://localhost:8080/swagger-ui/index.html` o `http://localhost:8080/v3/api-docs`

## H2 Console

`http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:pricesdb`, user: `sa`)

El objetivo principal es crear una aplicación o servicio utilizando el framework Spring Boot que ofrezca un punto de
acceso REST para realizar consultas sobre esta base de datos de precios.

#### Parámetros

| Nombre          | Tipo          | Obligatorio | Descripción                           |
|-----------------|---------------|-------------|---------------------------------------|
| applicationDate | LocalDateTime | Sí          | Fecha y hora para consultar el precio |
| productId       | Long          | Sí          | ID del producto                       |
| brandId         | Integer       | Sí          | ID de la marca                        |

#### Headers

| Nombre     | Valor                     | Obligatorio |
|------------|---------------------------|-------------|
| X-API-KEY  | `secret123` (por defecto) | Sí          |

## Test

### 1) 2020-06-14 10:00 -> priceList 1, 35.50

curl -X GET "http://localhost:8080/api/v1/prices?applicationDate=2020-06-14T10:00:00&productId=35455&brandId=1" -H "
X-API-KEY: secret123" -H "Accept: application/json"

### 2) 2020-06-14 16:00 -> priceList 2, 25.45

curl -X GET "http://localhost:8080/api/v1/prices?applicationDate=2020-06-14T16:00:00&productId=35455&brandId=1" -H "
X-API-KEY: secret123" -H "Accept: application/json"

### 3) 2020-06-14 21:00 -> priceList 1, 35.50

curl -X GET"http://localhost:8080/api/v1/prices?applicationDate=2020-06-14T21:00:00&productId=35455&brandId=1" -H "
X-API-KEY: secret123" -H "Accept: application/json"

### 4) 2020-06-15 10:00 -> priceList 3, 30.50

curl -X GET "http://localhost:8080/api/v1/prices?applicationDate=2020-06-15T10:00:00&productId=35455&brandId=1" -H "
X-API-KEY: secret123" -H "Accept: application/json"

### 5) 2020-06-16 21:00 -> priceList 4, 38.95

curl -X GET "http://localhost:8080/api/v1/prices?applicationDate=2020-06-16T21:00:00&productId=35455&brandId=1" -H "
X-API-KEY: secret123" -H "Accept: application/json"

## Manejo de errores

La API devuelve errores con el siguiente formato JSON:

```json
{
  "timestamp": "2025-08-31T17:15:10.8563679",
  "status": 401,
  "error": "Unauthorized",
  "message": "Invalid or missing API key",
  "path": "/api/v1/prices"
}
```

timestamp: fecha y hora del error

status: código HTTP

error: descripción breve

message: detalle del error

path: endpoint que causó el error

## Ejemplos de errores

| Error	                  | Código  | 	Mensaje                                     |
|-------------------------|---------|----------------------------------------------|
| Missing parameter       | 	400    | "productId" (o cualquier parámetro faltante) |
| Invalid parameter value | 	400	   | "productId must be >= 1"                     |
| Unauthorized            | 	401	   | "Invalid or missing API key"                 |
| Price not found         | 	404    | "No price found for the given criteria."     |

## Notas adicionales

La API asume Europe/Madrid si no se indica zona horaria.

Los endpoints de Swagger y H2 no requieren API Key.

## Próximos pasos

Seria interesnate añadir observabilidad mediante prometheus y grafana
