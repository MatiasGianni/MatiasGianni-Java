# API Gianni

API REST para la gestión de productos, desarrollada con **Spring Boot** y **Spring Data JPA**. Los datos se persisten en una base de datos **MySQL 8.0**.

## Tecnologías

- Java (compilación configurada con `--release 17`, ejecutada con JDK 25 / `JAVA_HOME`)
- Spring Boot (`4.2.0`) con Spring Web, Spring Data JPA / Hibernate y Validación
- MySQL 8.0 (`gianni_db`)
- Maven Wrapper (`./mvnw` / `mvnw.cmd`)

## Requisitos previos

- JDK moderna configurada en `JAVA_HOME`
- MySQL 8.0 en ejecución en `localhost:3306`
- PowerShell (o Postman / Thunder Client / REST Client) para probar los endpoints

## Configuración de la base de datos

La conexión se define en `src/main/resources/application.properties`:

```properties
spring.application.name=gianni

spring.datasource.url=jdbc:mysql://localhost:3306/gianni_db?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=facil.1234

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Con `createDatabaseIfNotExist=true` y `spring.jpa.hibernate.ddl-auto=update`, la base `gianni_db` y la tabla `productos` (`id`, `nombre`, `precio`, `stock`) se crean y actualizan automáticamente al iniciar la aplicación.

## Cómo compilar y ejecutar

Desde la carpeta del proyecto (`gianni`):

```powershell
.\mvnw.cmd clean package -DskipTests
```

Para ejecutar el JAR empaquetado usando la JDK de `JAVA_HOME`:

```powershell
if ($env:JAVA_HOME) {
    & "$env:JAVA_HOME\bin\java.exe" -jar target\gianni-0.0.1-SNAPSHOT.jar
} else {
    java -jar target\gianni-0.0.1-SNAPSHOT.jar
}
```

La API queda disponible en `http://localhost:8080`.

## Pruebas rápidas (`http://localhost:8080/api/productos`)

### Crear producto (`201 Created`)

```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/productos" `
  -Method Post `
  -ContentType "application/json; charset=utf-8" `
  -Body '{"nombre":"Teclado Mecanico","precio":45000,"stock":10}'
```

### Listar productos (`200 OK`)

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/productos" -Method Get
```

### Error de validación (`400 Bad Request`)

```powershell
try {
    Invoke-WebRequest -Uri "http://localhost:8080/api/productos" `
      -Method Post `
      -ContentType "application/json; charset=utf-8" `
      -Body '{"nombre":"","precio":-500,"stock":-1}'
} catch {
    $_.Exception.Response.GetResponseStream() | ForEach-Object {
        (New-Object System.IO.StreamReader($_)).ReadToEnd()
    }
}
```

### Producto inexistente (`404 Not Found`)

```powershell
try {
    $resp = Invoke-WebRequest -Uri "http://localhost:8080/api/productos/999" -Method Get
    "Status: " + [int]$resp.StatusCode
} catch {
    $r = $_.Exception.Response
    if ($r -and $r.StatusCode) {
        "Status: " + [int]$r.StatusCode
    }
}
```

### Consulta en MySQL

```sql
USE gianni_db;
SHOW TABLES;
DESCRIBE productos;
SELECT * FROM productos;
```

## Autor

Matías Gianni
