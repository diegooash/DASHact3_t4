<div align="center">

# Actividad 3 Tema 4. CRUD en Spring Boot y Relaciones

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Project-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Views-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)

**Instituto Tecnologico Nacional de Mexico - Instituto Tecnologico de Oaxaca**

| | |
|---|---|
| **Carrera** | Ingenieria en Sistemas Computacionales |
| **Materia** | Programacion Web |
| **Docente** | Adelina Martinez |
| **Actividad** | Actividad 3. CRUD en Spring Boot y Relaciones |
| **Alumno** | Diego Alonso Sanchez Hernandez |

[![GitHub Proyecto](https://img.shields.io/badge/GitHub-Repositorio-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/diegooash/DASHact3_t4.git)
[![VPS Proyecto](https://img.shields.io/badge/VPS-Proyecto-1E90FF?style=for-the-badge&logo=serverfault&logoColor=white)](http://auramusic.lat:8085/web/canciones)

</div>

---

## Descripcion

Este proyecto implementa un CRUD completo en Spring Boot conectado a MySQL. La tematica elegida fue un sistema de canciones y categorias musicales.

La entidad principal es `Cancion` y se relaciona con `Categoria` mediante una relacion muchos a uno.

---

## Entidades y relacion

- `Categoria`
- `Cancion`

Tipo de relacion implementada:

- `@OneToMany` en `Categoria`
- `@ManyToOne` en `Cancion`

Esto permite que una categoria tenga muchas canciones y que cada cancion pertenezca a una sola categoria.

---

## Funcionalidades

- Crear canciones
- Listar canciones
- Consultar canciones por ID
- Actualizar canciones
- Eliminar canciones
- Crear categorias desde una vista interna
- Mostrar la categoria asociada a cada cancion

---

## Endpoints principales

### API REST

| Endpoint | Metodo | Descripcion |
|---|---|---|
| `/canciones` | `POST` | Crea una nueva cancion |
| `/canciones` | `GET` | Lista todas las canciones |
| `/canciones/{id}` | `GET` | Consulta una cancion por ID |
| `/canciones/{id}` | `PUT` | Actualiza una cancion |
| `/canciones/{id}` | `DELETE` | Elimina una cancion |

### Vistas Thymeleaf

| Ruta | Descripcion |
|---|---|
| `/web/categorias` | Vista para crear y listar categorias |
| `/web/canciones` | Vista para listar canciones |
| `/web/canciones/nueva` | Formulario para crear canciones |

---

## Tecnologias usadas

- Java 21
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA
- Thymeleaf
- MySQL
- Maven Wrapper

---

## Ejecucion en local

```bash
cd dashact3_t4
./mvnw spring-boot:run
```

Rutas locales de prueba:

- `http://localhost:8080/web/categorias`
- `http://localhost:8080/web/canciones`
- `http://localhost:8080/canciones`

---

## Estructura general del proyecto

```text
dashact3_t4/
├── capturas/
│   ├── imagen0.png
│   ├── imagen1.png
│   ├── imagen2.png
│   ├── imagen3.png
│   ├── imagen4.png
│   ├── imagen5.png
│   ├── imagen7.png
│   ├── imagen8.png
│   ├── imagen9.png
│   └── imagen10.png
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/com/ash/dashact3_t4/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── Dashact3T4Application.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── templates/
│   │           ├── canciones/
│   │           └── categorias/
│   └── test/
```

---

## Evidencias

### Captura 1. Vista de categorias registradas

![Captura 1](capturas/imagen0.png)

*Figura 1. Vista de categorias creadas en el sistema para relacionarlas con las canciones registradas.*

### Captura 2. Formulario para crear una cancion

![Captura 2](capturas/imagen1.png)

*Figura 2. Formulario web en Thymeleaf utilizado para registrar una nueva cancion con su artista y categoria.*

### Captura 3. Vista inicial del CRUD de canciones

![Captura 3](capturas/imagen2.png)

*Figura 3. Vista principal del CRUD mostrando las canciones registradas junto con su categoria asociada.*

### Captura 4. Formulario para editar una cancion

![Captura 4](capturas/imagen3.png)

*Figura 4. Formulario web utilizado para modificar los datos de una cancion existente.*

### Captura 5. Resultado de la actualizacion en la vista

![Captura 5](capturas/imagen4.png)

*Figura 5. Vista del CRUD despues de actualizar la informacion de una cancion registrada.*

### Captura 6. Resultado de la eliminacion en la vista

![Captura 6](capturas/imagen5.png)

*Figura 6. Vista del CRUD despues de eliminar un registro y comprobar que la operacion se realizo correctamente.*

### Captura 7. Prueba POST para crear una cancion

![Captura 7](capturas/imagen7.png)

*Figura 7. Ejecucion del endpoint POST en Postman para registrar la cancion "Volver Volver" de Vicente Fernandez.*

### Captura 8. Prueba GET para listar canciones

![Captura 8](capturas/imagen8.png)

*Figura 8. Respuesta del endpoint GET mostrando las canciones registradas y la categoria anidada dentro del JSON.*

### Captura 9. Prueba PUT para actualizar una cancion

![Captura 9](capturas/imagen9.png)

*Figura 9. Ejecucion del endpoint PUT en Postman para actualizar los datos de una cancion existente.*

### Captura 10. Prueba DELETE para eliminar una cancion

![Captura 10](capturas/imagen10.png)

*Figura 10. Ejecucion del endpoint DELETE en Postman con respuesta exitosa de eliminacion.*

---

