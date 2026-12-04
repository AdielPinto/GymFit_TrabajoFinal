# GymFit – Proyecto final

## Base de datos local
El proyecto está configurado para PostgreSQL local:
- Base: `GymFit`
- Usuario: `postgres`
- Contraseña configurada: `1220`
- Puerto web: `10000`

Si la contraseña real de tu PostgreSQL es distinta, cambia `spring.datasource.password` en `src/main/resources/application.properties`.

Crear la base si aún no existe:
```sql
CREATE DATABASE "GymFit";
```

## Ejecutar
Desde la carpeta que contiene `pom.xml`:
```powershell
.\mvnw.cmd clean
.\mvnw.cmd spring-boot:run
```
Abrir http://localhost:10000

## Usuarios
- Administrador: `admin` / `Admin123!`
- Empleado: `empleado` / `Empleado123!`

El empleado puede consultar los módulos. El administrador puede realizar operaciones de mantenimiento y gestionar registros. Los endpoints API de escritura requieren ADMIN.

## API REST
- GET `/api/gym/resumen`
- GET `/api/gym/clientes`
- GET `/api/gym/clientes/{id}`
- POST `/api/gym/clientes` (ADMIN)
- PUT `/api/gym/clientes/{id}` (ADMIN)
- DELETE `/api/gym/clientes/{id}` (ADMIN)

## Consumidor en entorno diferente
Abre la carpeta `api-consumer` con VS Code y ejecuta `index.html` usando Live Server (puerto 5500). Ingresa credenciales y consulta el resumen o los clientes. El consumidor usa HTTP Basic.

## API externa de moneda
El panel principal integra Frankfurter API, servicio público de tipos de cambio, para convertir PEN a USD o EUR. No requiere token.

## Alcance y limitaciones
- La autenticación de usuarios se configura en memoria para facilitar la demostración académica; para producción conviene persistir usuarios y roles en la base de datos.
- La conversión depende de la disponibilidad del servicio externo y de conexión a Internet.
- El consumidor externo debe ejecutarse en `localhost:5500` para coincidir con CORS.

## Evidencias para documentación
Capturar: login como admin y empleado, dashboard, CRUD de clientes/membresías/entrenadores/reservas, detalle DTO, consumidor externo, resumen JSON y conversión de moneda.
