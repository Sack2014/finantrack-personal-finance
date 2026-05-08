# FinanTrack - Personal Finance Manager

FinanTrack es una aplicación web Full Stack para la gestión de finanzas personales. Permite registrar ingresos y gastos, clasificarlos por categorías y consultar un resumen mensual del balance financiero.

Este proyecto fue creado como parte de un portafolio profesional para demostrar habilidades en desarrollo Full Stack, construcción de APIs REST, manejo de bases de datos y creación de interfaces web funcionales.

## Tecnologías utilizadas

### Backend

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 Database
- PostgreSQL Driver
- Maven

### Frontend

- Angular
- TypeScript
- HTML
- CSS
- Consumo de API REST con HttpClient

## Funcionalidades

- Registro de ingresos.
- Registro de gastos.
- Gestión de categorías.
- Consulta de movimientos financieros.
- Eliminación de movimientos.
- Resumen mensual de ingresos, gastos y balance.
- Validaciones básicas en backend.
- Manejo centralizado de errores.

## Estructura del proyecto

```txt
finantrack-personal-finance/
├── backend/
│   └── finantrack-api/
├── frontend/
│   └── finantrack-web/
├── .gitignore
└── README.md
```

## Endpoints principales

### Categorías

```http
GET    /api/categorias
POST   /api/categorias
```

### Movimientos

```http
GET    /api/movimientos
GET    /api/movimientos/{id}
POST   /api/movimientos
PUT    /api/movimientos/{id}
DELETE /api/movimientos/{id}
```

### Resumen mensual

```http
GET /api/resumen/mensual?mes=5&anio=2026
```

## Cómo ejecutar el backend

Ingresar a la carpeta del backend:

```bash
cd backend/finantrack-api
```

Ejecutar la aplicación:

```bash
mvn spring-boot:run
```

La API quedará disponible en:

```txt
http://localhost:8080
```

La consola de H2 estará disponible en:

```txt
http://localhost:8080/h2-console
```

Datos de conexión H2:

```txt
JDBC URL: jdbc:h2:mem:finantrackdb
User: sa
Password: 
```

## Cómo ejecutar el frontend

Ingresar a la carpeta del frontend:

```bash
cd frontend/finantrack-web
```

Instalar dependencias:

```bash
npm install
```

Ejecutar Angular:

```bash
npm start
```

La aplicación web quedará disponible en:

```txt
http://localhost:4200
```

## Ejemplo de JSON para crear un movimiento

```json
{
  "descripcion": "Pago de salario mensual",
  "monto": 1800000,
  "tipo": "INGRESO",
  "fecha": "2026-05-01",
  "categoriaId": 3
}
```

## Objetivo profesional

Este proyecto busca evidenciar competencias en:

- Desarrollo backend con Java y Spring Boot.
- Diseño de APIs REST.
- Persistencia de datos con JPA.
- Integración frontend-backend.
- Desarrollo frontend con Angular.
- Organización de repositorios para GitHub.
- Documentación técnica básica.

## Autor

Desarrollado por Faber Palacio.
