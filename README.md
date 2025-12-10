# Gestión del Proceso de Trabajo de Grado (GTG)

Repositorio del sistema distribuido para la gestión del proceso de trabajo de grado de la Universidad del Cauca.  
La solución está basada en microservicios desarrollados con Spring Boot, comunicación asíncrona mediante RabbitMQ, autenticación centralizada y un API Gateway.

## 1. Arquitectura general

El sistema está compuesto por los siguientes componentes principales:

- api-gateway  
  Enrutador y punto de entrada único al sistema. Aplica seguridad, validación de tokens y redirección de peticiones hacia los microservicios internos.

- acces  
  Microservicio de acceso y gestión de usuarios. Maneja registro, autenticación institucional e integración con Keycloak.

- processesms  
  Microservicio encargado del flujo de procesos asociados al trabajo de grado (Formularios, Formato A, anteproyectos, asignación de evaluadores).

- notificationms  
  Microservicio de notificaciones. Consume eventos desde RabbitMQ y envía notificaciones (por ejemplo, correos simulados o logs).

- reportsms  
  Microservicio para generación de reportes consolidados a partir de la información de otros microservicios.

- client  
  Cliente de usuario (interfaz gráfica o frontend). Consume los servicios expuestos a través del API Gateway.

- DB  
  Archivos relacionados con la configuración de base de datos.

- Documentos  
  Contiene documentación del proyecto, entregables por corte y material de soporte.

La arquitectura sigue principios de microservicios, arquitectura hexagonal y Domain Driven Design, donde cada servicio encapsula su propio dominio y expone únicamente las interfaces necesarias.

## 2. Tecnologías utilizadas

- Java 21
- Spring Boot 3.5.7 y 4.0.0 (dependiendo del microservicio)
- Spring WebMVC y WebFlux
- Spring Cloud Gateway
- Spring Security y OAuth2 Resource Server
- JPA / Hibernate
- PostgreSQL
- RabbitMQ (spring-boot-starter-amqp)
- Lombok
- MapStruct (en reportsms)
- SpringDoc OpenAPI (en processesms)
- Jackson Databind
- Maven

## 3. Estructura del repositorio

Estructura de carpetas a nivel de raíz:

- acces  
  Microservicio de autenticación y usuarios. Proyecto Maven con configuración de Spring Boot 3.5.7 y Java 21.

- api-gateway  
  API Gateway del sistema. Implementado con spring-cloud-starter-gateway-server-webflux y Spring Security.

- notificationms  
  Microservicio de notificaciones. Usa Spring Boot, JPA, PostgreSQL y RabbitMQ para consumir mensajes y registrar o enviar notificaciones.

- processesms  
  Microservicio de procesos. Gestiona el flujo principal del trabajo de grado e integra validaciones, mensajería y documentación con SpringDoc OpenAPI.

- reportsms  
  Microservicio de reportes. Usa JPA, PostgreSQL y MapStruct para construir vistas de datos y reportes consolidados.

- client  
  Cliente del sistema. Contiene el código del frontend o de la interfaz de usuario.

- DB  
  Recursos relacionados con la base de datos (scripts o configuración).

- Documentos  
  Documentación de segundo y tercer corte, diagramas y demás artefactos de análisis y diseño.

Cada directorio de microservicio es un proyecto Maven independiente con su propio `pom.xml`, `src/main/java`, `src/main/resources` y configuración de pruebas en `src/test/java`.

## 4. Requisitos previos

Para compilar y ejecutar los servicios se requiere:

- JDK 21
- Maven 3.9 o superior
- PostgreSQL instalado y accesible, con las bases de datos configuradas según los `application.properties` de cada servicio
- RabbitMQ en ejecución para la mensajería asíncrona
- Opcional: Keycloak configurado como proveedor de identidad (según la definición de Access y Gateway)

## 5. Compilación del proyecto

Desde la carpeta raíz del repositorio:

```bash
cd acces
mvn clean install

cd ../api-gateway
mvn clean install

cd ../notificationms
mvn clean install

cd ../processesms
mvn clean install

cd ../reportsms
mvn clean install
