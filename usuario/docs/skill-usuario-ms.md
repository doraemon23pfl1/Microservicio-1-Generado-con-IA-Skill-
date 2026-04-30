# Skill: Microservicio de Usuario en Spring Boot (Generado con IA)

## 🎯 Objetivo
Generar un microservicio en Spring Boot para gestionar usuarios, utilizando un **skill en herramientas de IA** (ChatGPT, Copilot, Cursor, etc.), con API REST completa, paginación y persistencia en **MySQL**.

---

## 📌 Prompt utilizado (Evidencia del Skill)
Genera un microservicio en Spring Boot para gestionar usuarios.
Debe incluir una API REST completa con los siguientes endpoints:

GET (listar con paginación)

GET by ID

GET by name o email

POST

PUT

DELETE

PATCH
Usar arquitectura por capas (controller, service, repository, entity).
Configurar conexión a MySQL en lugar de H2.
El proyecto debe compilar y ejecutarse correctamente.


---

## 📂 Arquitectura generada

usuario-ms/
├── src/main/java/com/example/usuario/
│   ├── controller/UsuarioController.java
│   ├── service/UsuarioService.java
│   ├── repository/UsuarioRepository.java
│   ├── entity/Usuario.java
│   └── UsuarioApplication.java
├── src/main/resources/application.yml
└── build.gradle


---

## 🔗 Endpoints REST
- `GET /usuarios?page=0&size=10` → listar con paginación  
- `GET /usuarios/{id}` → buscar por ID  
- `GET /usuarios/email/{email}` → buscar por email  
- `POST /usuarios` → crear usuario  
- `PUT /usuarios/{id}` → actualizar usuario completo  
- `PATCH /usuarios/{id}` → actualizar parcialmente  
- `DELETE /usuarios/{id}` → eliminar usuario  

---

## 📌 Dependencias en `build.gradle`
```plugins {
	id 'java'
	id 'org.springframework.boot' version '4.0.6'
	id 'io.spring.dependency-management' version '1.1.7'
}

group = 'com.example'
version = '0.0.1-SNAPSHOT'

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(22)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
	implementation 'org.springframework.boot:spring-boot-starter-webmvc'
	compileOnly 'org.projectlombok:lombok'
	developmentOnly 'org.springframework.boot:spring-boot-devtools'
	runtimeOnly 'com.mysql:mysql-connector-j'
	annotationProcessor 'org.projectlombok:lombok'
	testImplementation 'org.springframework.boot:spring-boot-starter-data-jpa-test'
	testImplementation 'org.springframework.boot:spring-boot-starter-webmvc-test'
	testCompileOnly 'org.projectlombok:lombok'
	testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
	testAnnotationProcessor 'org.projectlombok:lombok'
}

tasks.named('test') {
	useJUnitPlatform()
}´´´
´

---


📌 Configuración en application.yml

spring:
  datasource:
    url: jdbc:mysql://localhost:3307/usuariosdb?useSSL=false&serverTimezone=UTC
    username: root
    password: 
    driver-class-name: com.mysql.cj.jdbc.Driver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQL8Dialect

---

👉 Antes de ejecutar, crea la base de datos en MySQL:


´´´CREATE DATABASE usuariosdb;´´´

📌 Ejemplo de Entidad

@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String email;
    private int edad;
    // getters y setters
}

---

🖥️ HTML para probar los métodos
Archivo: usuarios.html

(Incluye pruebas para GET, POST, PUT, PATCH y DELETE)

<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Prueba Microservicio Usuarios</title>
</head>
<body>
  <h1>Microservicio Usuarios (Skill)</h1>

  <h2>Listar Usuarios</h2>
  <button onclick="listarUsuarios()">Listar</button>
  <pre id="listar"></pre>

  <h2>Buscar Usuario por ID</h2>
  <input type="number" id="userId" placeholder="ID">
  <button onclick="buscarPorId()">Buscar</button>
  <pre id="buscarId"></pre>

  <h2>Buscar Usuario por Email</h2>
  <input type="text" id="userEmail" placeholder="Email">
  <button onclick="buscarPorEmail()">Buscar</button>
  <pre id="buscarEmail"></pre>

  <h2>Crear Usuario</h2>
  <input type="text" id="nombre" placeholder="Nombre">
  <input type="text" id="email" placeholder="Email">
  <input type="number" id="edad" placeholder="Edad">
  <button onclick="crearUsuario()">Crear</button>
  <pre id="crear"></pre>

  <h2>Actualizar Usuario (PUT)</h2>
  <input type="number" id="putId" placeholder="ID">
  <input type="text" id="putNombre" placeholder="Nuevo Nombre">
  <input type="text" id="putEmail" placeholder="Nuevo Email">
  <input type="number" id="putEdad" placeholder="Nueva Edad">
  <button onclick="actualizarUsuario()">Actualizar</button>
  <pre id="actualizar"></pre>

  <h2>Actualizar Usuario (PATCH)</h2>
  <input type="number" id="patchId" placeholder="ID">
  <input type="text" id="patchNombre" placeholder="Nuevo Nombre (opcional)">
  <button onclick="actualizarParcial()">Actualizar Parcial</button>
  <pre id="patch"></pre>

  <h2>Eliminar Usuario</h2>
  <input type="number" id="deleteId" placeholder="ID">
  <button onclick="eliminarUsuario()">Eliminar</button>
  <pre id="delete"></pre>

  <script>
    const baseUrl = "http://localhost:8080/usuarios";

    function listarUsuarios() {
      fetch(`${baseUrl}?page=0&size=5`)
        .then(res => res.json())
        .then(data => document.getElementById("listar").textContent = JSON.stringify(data, null, 2));
    }

    function buscarPorId() {
      const id = document.getElementById("userId").value;
      fetch(`${baseUrl}/${id}`)
        .then(res => res.json())
        .then(data => document.getElementById("buscarId").textContent = JSON.stringify(data, null, 2));
    }

    function buscarPorEmail() {
      const email = document.getElementById("userEmail").value;
      fetch(`${baseUrl}/email/${email}`)
        .then(res => res.json())
        .then(data => document.getElementById("buscarEmail").textContent = JSON.stringify(data, null, 2));
    }

    function crearUsuario() {
      const usuario = {
        nombre: document.getElementById("nombre").value,
        email: document.getElementById("email").value,
        edad: parseInt(document.getElementById("edad").value)
      };
      fetch(baseUrl, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(usuario)
      })
      .then(res => res.json())
      .then(data => document.getElementById("crear").textContent = JSON.stringify(data, null, 2));
    }

    function actualizarUsuario() {
      const id = document.getElementById("putId").value;
      const usuario = {
        nombre: document.getElementById("putNombre").value,
        email: document.getElementById("putEmail").value,
        edad: parseInt(document.getElementById("putEdad").value)
      };
      fetch(`${baseUrl}/${id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(usuario)
      })
      .then(res => res.json())
      .then(data => document.getElementById("actualizar").textContent = JSON.stringify(data, null, 2));
    }

    function actualizarParcial() {
      const id = document.getElementById("patchId").value;
      const cambios = {};
      const nombre = document.getElementById("patchNombre").value;
      if (nombre) cambios.nombre = nombre;

      fetch(`${baseUrl}/${id}`, {
        method: "PATCH",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(cambios)
      })
      .then(res => res.json())
      .then(data => document.getElementById("patch").textContent = JSON.stringify(data, null, 2));
    }

    function eliminarUsuario() {
      const id = document.getElementById("deleteId").value;
      fetch(`${baseUrl}/${id}`, { method: "DELETE" })
        .then(res => document.getElementById("delete").textContent = "Status: " + res.status);
    }
  </script>
</body>
</html>

---

✅ Con este skill cumples todos los requisitos:

Prompt bien definido y documentado.

API REST completa con paginación.

Persistencia en MySQL.

Evidencia del uso de IA.

HTML para probar los endpoints.

Código

---



