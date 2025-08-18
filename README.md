# README.md - Literalura

## 📚 Descripción del Proyecto
Literalura es una aplicación Java con Spring Boot que permite buscar libros por título, listar libros y autores registrados, filtrar por idioma y encontrar autores vivos en un año determinado. Los datos se obtienen de la API [Gutendex](https://gutendex.com/) y se almacenan en una base de datos PostgreSQL.

## 🛠️ Tecnologías Utilizadas
- Java 21
- Spring Boot 3.5.4
- Spring Data JPA
- PostgreSQL
- Jackson (para el manejo de JSON)
- Maven

## 📂 Estructura del Proyecto
```
src/
├── main/
│   ├── java/
│   │   └── com.alura.literalura/
│   │       ├── model/          # Entidades y DTOs
│   │       ├── repository/     # Repositorios JPA
│   │       ├── service/        # Lógica de servicios
│   │       ├── principal/      # Lógica principal de la aplicación
│   │       └── LiteraluraApplication.java
│   └── resources/
│       └── application.properties
```

## 🏗️ Modelo de Datos
### Entidades Principales
1. **Autor**
   - `id`: Identificador único
   - `nombre`: Nombre del autor (único)
   - `anioNacimiento`: Año de nacimiento
   - `anioFallecimiento`: Año de fallecimiento
   - `libros`: Lista de libros asociados (relación OneToMany)

2. **Libro**
   - `id`: Identificador único
   - `titulo`: Título del libro (único)
   - `autor`: Autor del libro (relación ManyToOne)
   - `idioma`: Idioma del libro
   - `cantidadDescargas`: Número de descargas

## 🎯 Funcionalidades
1. **Buscar libro por título**: Consulta la API y almacena el libro con su autor
2. **Listar libros registrados**: Muestra todos los libros almacenados
3. **Listar autores registrados**: Muestra autores con sus libros
4. **Autores vivos en un año**: Filtra autores que vivían en un año específico
5. **Libros por idioma**: Filtra libros por idioma (español, inglés, francés o portugués)

## 🚀 Cómo Ejecutar
1. Clona el repositorio
2. Configura tu base de datos PostgreSQL en `application.properties`
3. Ejecuta la aplicación:
   ```bash
   mvn spring-boot:run
   ```

## ⚙️ Configuración
Edita `application.properties` con tus credenciales:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
```

## 📝 Ejemplo de Uso
1. Selecciona "Buscar libro por título"
2. Ingresa "Pride and Prejudice"
3. El sistema mostrará los detalles y guardará el libro con su autor
4. Usa las otras opciones para explorar los datos almacenados

## 🌟 Características Destacadas
- Manejo de relaciones JPA (OneToMany/ManyToOne)
- Consultas personalizadas con JPQL
- Validación de datos duplicados
- Formateo elegante de salida en consola

## 📊 Ejemplo de Salida
```
----------------- AUTOR ------------------
Nombre: Austen, Jane
Año nacimiento: 1775
Año fallecimiento: 1817
Libros: [Emma, Pride and Prejudice]
-------------------------------------------
```

## 📌 Notas
- La aplicación usa la API pública de Gutendex
- Los datos se persisten localmente en PostgreSQL
- Se manejan casos de autores sin libros y validación de duplicados
