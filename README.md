# Sistema de Gestión Hotelera

Aplicación full-stack para gestión de habitaciones, reservas y usuarios.

## Stack Tecnológico
- **Backend:** Spring Boot (Java) + Base de Datos postgres
- **Frontend:** Angular 20 (Standalone + Signals)
- **Infraestructura:** Docker & Docker Compose

## Levantar el proyecto con Docker

1. Asegúrate de tener **Docker** y **Docker Compose** instalados.
2. En la raíz del proyecto, ejecuta:

```bash
docker compose up --build -d
```
Para detener los contenedores:
```bash
docker compose down
```

Accesos y Puertos
Frontend (Angular): http://localhost:4200 (o http://localhost según tu puerto en Docker)

Backend (API Spring Boot): http://localhost:8080/api/v1

Credenciales de Administrador
Correo: admin@correo.com

Contraseña: admin123

(Los usuarios nuevos se registran automáticamente con rol CLIENTE desde /auth/register.)
