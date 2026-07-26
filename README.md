# Caso: Clínica Veterinaria (Java POO + React)

## Cómo se conectan las dos partes

Elegiste Java "POO puro, sin framework" para el backend. Eso es perfecto para
mostrar clases, herencia y encapsulamiento, pero React (que corre en el
navegador) solo sabe hablar por HTTP — necesita algo que exponga los datos
como una API. Por eso el backend no usa Spring, pero sí usa
`com.sun.net.httpserver.HttpServer`, que viene incluido en el JDK (no es una
librería externa, es Java estándar). Así seguimos siendo "sin framework" y
React igual puede consumir los datos.

## Estructura

```
clinica-veterinaria/
  backend/     → Java: modelo (POO), acceso a datos (JDBC + H2), servidor HTTP
  frontend/    → React: lista de mascotas, formulario para agregar/eliminar
```

## Orden para probarlo

1. Sigue `backend/README.md` para descargar H2, compilar y correr el backend (puerto 8080).
2. Sigue `frontend/README.md` para instalar y correr React (puerto 5173).
3. Abre el navegador: deberías ver la lista de mascotas (vacía al inicio) y
   poder agregar/eliminar desde el formulario.

## Conceptos de POO que puedes mencionar en la sustentación

- **Abstracción**: `Persona` es una clase abstracta — no se puede crear un
  objeto `Persona` directo, solo tiene sentido a través de sus hijas.
- **Herencia**: `Dueno` y `Veterinario` heredan de `Persona`.
- **Polimorfismo**: cada subclase implementa `getRol()` de forma distinta.
- **Encapsulamiento**: todos los campos son `private`/`protected`, se accede
  con getters y setters.
- **Separación de capas**: `model` (qué son las cosas), `dao` (cómo se
  guardan), `server` (cómo se exponen al mundo exterior).

## Posibles extensiones (si te piden algo más completo)

- Agregar CRUD completo para `Dueno` y `Veterinario` (ya están las clases,
  solo faltaría su DAO y sus rutas, calcados de `MascotaDAO`/`ApiServer`).
- Agregar una clase `Cita` que relacione `Mascota` con `Veterinario` y una
  fecha, para modelar las citas de la clínica.
- Formulario de edición en React (ya tienes crear/eliminar; editar sería
  un `PUT` igual al `POST` pero con el id).
