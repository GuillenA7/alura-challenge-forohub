# 💬 Challenge ForoHub - Alura ONE

ForoHub es una API REST desarrollada en Java que simula el funcionamiento de un foro de discusión técnico, donde los usuarios pueden crear tópicos, responder preguntas y participar en conversaciones relacionadas con cursos.

Este proyecto forma parte del Challenge Back-End del programa Oracle Next Education, cuyo objetivo es practicar el desarrollo de APIs seguras utilizando Spring Boot, autenticación con JSON Web Token y persistencia de datos en una base de datos relacional.

---

## 📌 Funcionalidades
- Autenticación con JWT

  |Método|    	Endpoint    |               	Descripción |
  | :--- |:---------------:|---------------------------:|
  |POST|    	/login	     |Iniciar sesión y obtener JWT |
  |POST|    	/users	     | Registrar un nuevo usuario |

- CRUD de Tópicos

|Método	|Endpoint	|Descripción|
| :--- |:---------------:|---------------------------:|
|GET	|/topics	|Lista todos los tópicos (con paginación y ordenamiento)|
|GET	|/topics/{id}|	Obtiene el detalle de un tópico|
|POST	|/topics	|Crea un nuevo tópico|
|PUT	|/topics/{id}	|Actualiza un tópico|
|DELETE	|/topics/{id}	|Elimina un tópico|

- Ver detalles de un tópico específico
- Interacción en el foro
- CRUD de cursos

| Método	                                            |                   Endpoint	                   |                         Descripción |
|:---------------------------------------------------|:---------------------------------------------:|------------------------------------:|
| GET	                                               |                   /courses	                   |        Lista los cursos disponibles |
| POST	                                              |                   /courses	                   |             Registra un nuevo curso |
| POST	| /responses| 	Publica una respuesta en un tópico |

---

## 🛠️ Tecnologías utilizadas
- **Java 17+**
- **Spring Boot**
- **Spring Security**
- **Spring Data JPA**
- **MySQL**
- **JSON Web Token**

---

## 🔐 Seguridad y Autenticación
### 1. Registro de usuario
El usuario crea una cuenta y su contraseña se almacena usando hashing con BCrypt.

### 2. Inicio de sesión
El usuario envía sus credenciales (email y password) y, si son válidas, el sistema genera un Token JWT.

### 3. Autorización
Para acceder a rutas protegidas, el cliente debe incluir el token en el header.
Este token será validado por Spring Security antes de permitir el acceso al recurso solicitado.

---

## ⚙️ Configuración de la base de datos               
### 1. Crear la base de datos
```
CREATE DATABASE forohub;
```

### 2. Configurar application.properties
Ubicado en:
```
src/main/resources/application.properties
```
Agregar:
```
spring.datasource.url=jdbc:mysql://localhost/forohub
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_CONTRASEÑA

api.security.secret=${JWT_SECRET:tu_codigo}
```

---

## ▶️ Cómo ejecutar el proyecto

1. Clonar el repositorio: ``git clone https://github.com/tu-usuario/forohub.git``

2. Abrir el proyecto en IntelliJ IDEA

3. Configurar la base de datos en application.properties

4. Ejecutar la aplicación:``mvn spring-boot:run``
 
5. Probar los endpoints utilizando herramientas como Postman o Insomnia.