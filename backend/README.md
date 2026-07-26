# Backend - Clínica Veterinaria (Java POO puro)

No usa Spring ni ningún framework: solo Java + JDBC + `com.sun.net.httpserver`
(que ya viene incluido en el JDK).

## 1. Descargar el driver de H2

Necesitas el .jar de H2 (la base de datos) porque Java no trae drivers de BD.
Descárgalo aquí: https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar

Guárdalo en una carpeta `lib/` dentro de `backend/`, así:

```
backend/
  lib/
    h2-2.2.224.jar
  src/
    ...
```

## 2. Compilar

Desde la carpeta `backend/`:

```bash
javac -cp "lib/h2-2.2.224.jar" -d out $(find src -name "*.java")
```

## 3. Ejecutar

```bash
java -cp "out;lib/h2-2.2.224.jar" Main        # Windows
java -cp "out:lib/h2-2.2.224.jar" Main        # Linux/Mac
```

Verás en consola:
```
Base de datos lista.
Servidor escuchando en http://localhost:8080
```

## 4. Probar la API (con el navegador o Postman)

- `GET    http://localhost:8080/api/mascotas`       → listar todas
- `GET    http://localhost:8080/api/mascotas/1`      → una mascota
- `POST   http://localhost:8080/api/mascotas`        → crear (body JSON)
- `PUT    http://localhost:8080/api/mascotas/1`       → actualizar
- `DELETE http://localhost:8080/api/mascotas/1`       → eliminar

Ejemplo de body para crear (POST):
```json
{"nombre":"Firulais","especie":"Perro","raza":"Labrador","edad":3,"duenoId":1}
```

## Estructura (capas de POO)

- `model/` → clases del dominio (Persona abstracta, Dueno, Veterinario heredan de ella; Mascota)
- `dao/`   → acceso a datos (ConexionBD, MascotaDAO con el CRUD)
- `server/` → expone la API REST para que React la consuma
- `Main.java` → arranca todo
