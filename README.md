# ElectroMantención — Backend de Microservicios

Sistema backend distribuido basado en arquitectura de microservicios para la gestión operativa de mantenimiento industrial, control de asistencia en terreno y administración de órdenes de servicio técnico.

## Integrantes del Equipo
* Krishna Contreras
* Matías Contreras

---

## Descripción del Proyecto
**ElectroMantención** conecta a técnicos de mantenimiento industrial en terreno y administradores mediante una aplicación móvil nativa en Android (Jetpack Compose). El backend provee una API REST desacoplada en tres microservicios independientes desplegados en Render con Docker, respaldados por persistencia en PostgreSQL.

---

## Arquitectura y Microservicios Desplegados

| Carpeta / Microservicio | Responsabilidad Principal | URL Base en Producción (Render) |
| :--- | :--- | :--- |
| **`ms-usuarios`** | Registro, validación de credenciales (RUT/Correo), gestión de roles (`TECNICO`, `ADMINISTRADOR`) y especialidades. | `https://ms-usuarios-m77p.onrender.com/` |
| **`ms-servicios`** | Creación, consulta y seguimiento de órdenes de mantenimiento industrial (`OT-001`, detalles técnicos y estados). | `https://ms-servicios.onrender.com/` |
| **`ms-asistencia`** | Registro y consulta de marcas de entrada y salida de jornada laboral en terreno. | `https://ms-asistencia-ebur.onrender.com/` |

---

## Tecnologías Utilizadas
* **Lenguaje:** Java 21 (Eclipse Temurin)
* **Framework:** Spring Boot 3 (Spring Web, Spring Data JPA)
* **Base de Datos:** PostgreSQL (Cloud)
* **Pruebas Unitarias:** JUnit 5 & Mockito
* **Contenedores y Despliegue:** Docker (`Dockerfile` multi-stage con Maven 3.9.6) & Render Cloud
* **Cliente Móvil:** Android (Kotlin, Jetpack Compose, MVVM, Retrofit, SQLite)

---

## Estructura del Repositorio

```text
ElectroMantencion-Backend/
├── ms-usuarios/          # Microservicio de autenticación y gestión de usuarios
├── ms-servicios/         # Microservicio de órdenes de trabajo y mantenimiento
├── ms-asistencia/        # Microservicio de control de entrada/salida laboral
└── README.md             # Documentación general del proyecto