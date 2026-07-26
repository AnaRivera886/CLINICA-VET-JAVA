package model;

// Clase abstracta: no se puede instanciar directamente.
// Dueno y Veterinario heredan de aquí (HERENCIA).
public abstract class Persona {
    protected int id;
    protected String nombre;
    protected String telefono;

    public Persona(int id, String nombre, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    // Método abstracto: cada subclase lo implementa a su manera (POLIMORFISMO)
    public abstract String getRol();

    // Getters y setters (ENCAPSULAMIENTO: los campos son protected/private,
    // se accede a través de estos métodos)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return "#" + id + " - " + nombre + " (" + getRol() + ") - Tel: " + telefono;
    }
}
