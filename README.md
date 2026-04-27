# DistriDB - Calculadora Distribuida con Spring Boot y MySQL

Proyecto backend de una calculadora distribuida donde cada operacion se ejecuta en un nodo MySQL diferente usando procedimientos almacenados y un servicio Spring Boot como capa de orquestacion.

## Arquitectura

- Nodo 1: `suma` (puerto `3307`)
- Nodo 2: `resta` (puerto `3308`)
- Nodo 3: `multiplicacion` (puerto `3309`)
- Nodo 4: `division` (puerto `3310`)

Cada nodo tiene:

- su propia base de datos,
- tabla `operaciones`,
- procedimiento almacenado (`sp_suma`, `sp_resta`, `sp_multiplicacion`, `sp_division`).

La API Spring Boot enruta la solicitud al repositorio correcto segun el tipo de operacion y retorna el resultado al cliente.

## Stack Tecnologico

- Java 21
- Spring Boot 4
- Spring Data JPA
- MySQL 8
- Docker Compose
- Maven Wrapper (`mvnw`, `mvnw.cmd`)

## Estructura Principal

- `docker-compose.yml`: define los 4 contenedores MySQL.
- `nodo1-suma/`, `nodo2-resta/`, `nodo3-multi/`, `nodo4-div/`: scripts SQL de inicializacion.
- `src/main/java/.../config`: configuracion multi-datasource por nodo.
- `src/main/java/.../repository`: repositorios con `@Procedure`.
- `src/main/java/.../service/CalculadoraService.java`: logica de negocio y enrutamiento.
- `src/main/java/.../controller/CalculadoraController.java`: endpoints REST.
- `src/main/resources/application.properties`: conexiones JDBC por nodo.

## Requisitos Previos

- Docker Desktop instalado y en ejecucion
- Java 21
- (Opcional) Maven instalado, aunque se recomienda usar wrapper

## Levantar las Bases de Datos (Nodos)

Desde la raiz del proyecto:

```bash
docker compose up -d
```

Esto crea los 4 contenedores y ejecuta automaticamente los scripts SQL montados en `/docker-entrypoint-initdb.d`.

Si necesitas recrear procedimientos/tablas desde cero:

```bash
docker compose down -v
docker compose up -d
```

## Ejecutar la API

En Windows:

```bash
.\mvnw.cmd spring-boot:run
```

En Linux/Mac:

```bash
./mvnw spring-boot:run
```

Por defecto la API queda en `http://localhost:8080`.

## Endpoints

### 1) Calcular operacion

- Metodo: `POST`
- URL: `/api/calcular`
- Body JSON:

```json
{
  "operacion": "suma",
  "a": 10,
  "b": 5
}
```

Valores permitidos para `operacion`:

- `suma`
- `resta`
- `multiplicacion`
- `division`

Respuesta esperada:

```json
{
  "operacion": "suma",
  "a": 10.0,
  "b": 5.0,
  "resultado": 15.0
}
```

### 2) Obtener consolidado

- Metodo: `GET`
- URL: `/api/consolidado`

Devuelve el historial combinado de operaciones en los 4 nodos.

## Ejemplos Rapidos con curl

```bash
curl -X POST http://localhost:8080/api/calcular ^
  -H "Content-Type: application/json" ^
  -d "{\"operacion\":\"division\",\"a\":20,\"b\":4}"
```

```bash
curl http://localhost:8080/api/consolidado
```

## Procedimientos Almacenados y Parametro OUT

Los procedimientos fueron definidos con firma `IN, IN, OUT` para compatibilidad con la invocacion de Spring Data JPA:

- `sp_suma(IN a DOUBLE, IN b DOUBLE, OUT p_resultado DOUBLE)`
- `sp_resta(IN a DOUBLE, IN b DOUBLE, OUT p_resultado DOUBLE)`
- `sp_multiplicacion(IN a DOUBLE, IN b DOUBLE, OUT p_resultado DOUBLE)`
- `sp_division(IN a DOUBLE, IN b DOUBLE, OUT p_resultado DOUBLE)`

En division por cero, el procedimiento asigna `NULL` al `OUT` y registra la operacion en estado de error en la tabla.

## Errores Comunes

- **No conecta a MySQL**: verifica que Docker este corriendo y que los puertos `3307-3310` esten libres.
- **Error de parametros del procedimiento**: recrea contenedores con `docker compose down -v` para recargar scripts.
- **Credenciales invalidas**: revisa `src/main/resources/application.properties`.

## Proximas Mejoras Sugeridas

- Agregar pruebas de integracion para cada procedimiento almacenado.
- Agregar validacion de entrada con Bean Validation (`@Valid`).
- Exponer documentacion OpenAPI/Swagger.
- Externalizar credenciales a variables de entorno.

