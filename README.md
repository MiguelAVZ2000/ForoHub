# ForoHub - Challenge Alura Back End

## Descripcion del Proyecto

ForoHub es una API REST robusta desarrollada con Java y Spring Boot que replica el funcionamiento interno de un foro de discusion. El proyecto permite gestionar topicos, usuarios y respuestas, implementando un sistema completo de persistencia de datos y seguridad avanzada mediante tokens JWT (JSON Web Tokens).

Este proyecto forma parte del Challenge Back End de Alura Latam y Oracle Next Education.

## Funcionalidades Principales (CRUD)

La API permite realizar las siguientes operaciones sobre los recursos del foro:

### Topicos (/topicos)

- Registrar: Crear un nuevo topico validando que no existan duplicados (titulo y mensaje).
- Listar: Visualizar todos los topicos con paginacion y ordenamiento por fecha.
- Detallar: Consultar la informacion completa de un topico especifico por su ID.
- Actualizar: Modificar el titulo, mensaje, estado, autor y curso de un topico existente.
- Eliminar: Borrar un topico de la base de datos de forma permanente.

### Usuarios (/usuarios)

- Registro: Dar de alta nuevos usuarios con contrasenas encriptadas mediante BCrypt.
- Gestion: Listar, detallar y eliminar usuarios del sistema.

### Respuestas (/respuestas)

- Interactuar: Los usuarios pueden responder a topicos existentes.
- Solucion: Marcar respuestas como la solucion definitiva a una duda.

### Seguridad y Autenticacion

- Login: Endpoint /login para autenticar usuarios registrados.
- JWT: Generacion de tokens seguros con expiracion de 2 horas.
- Filtros: Proteccion de rutas mediante un filtro de seguridad personalizado (SecurityFilter).

## Tecnologias Utilizadas

- Java 17
- Spring Boot 3.4.0
- Spring Data JPA (Persistencia)
- Spring Security (Autenticacion y Autorizacion)
- MySQL (Base de Datos Relacional)
- Flyway (Migraciones de Base de Datos)
- Lombok (Productividad en el codigo)
- Jakarta Validation (Validacion de Beans)
- Auth0 JWT (Gestion de Tokens)

## Modelo de Datos

La base de datos consta de las siguientes tablas principales:

- usuarios: Almacena credenciales y datos de perfil.
- cursos: Clasifica los topicos por tematica y categoria.
- topicos: Entidad central que vincula autores y cursos.
- respuestas: Mensajes asociados a un topico.

## Configuracion y Ejecucion

### Requisitos Previos

- JDK 17 o superior.
- Maven 3.6+.
- MySQL Server 8.0+.
- Node.js/npm (opcional, para gestionar comandos).

### Pasos para ejecutar

1. Clonar el repositorio.
2. Configurar las variables de entorno o el archivo application.properties con tus credenciales de MySQL:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/forohub_db
   spring.datasource.username=tu_usuario
   spring.datasource.password=tu_password
   api.security.token.secret=tu_secreto_jwt
   ```

3. Ejecutar las migraciones y la aplicacion usando npm:

   ```bash
   npm start
   ```

   *O alternativamente con Maven:*

   ```bash
   mvn spring-boot:run
   ```

## Pruebas de la API

Se recomienda utilizar herramientas como Insomnia o Postman.

1. Realice un POST a /login con email y contraseña para obtener el token.
2. Copie el token e inclúyalo en el Header de las peticiones protegidas:
   `Authorization: Bearer <tu_token>`

---

Desarrollado por Miguel Vargas como parte del programa Alura/ONE.
