# Liga Master API

Sistema de gestion de jugadores de futbol con Spring Boot y SQLite.

## Requisitos

- Java 17 o superior
- Maven (incluido con mvnw)

## Ejecutar

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

Abrir en el navegador: **http://localhost:8080**

## Funcionalidades

- Registro de jugadores
- Busqueda por posicion
- Jugador mas caro de la liga
- Ranking por valor de mercado
- Historial de equipos

## Estructura

```
src/main/java/com/Liga/LigaMaster/
├── Models/          - Entidades JPA
├── TaskRepository/  - Repositorios
├── Services/        - Logica de negocio
└── TaskController/  - Controladores
```
