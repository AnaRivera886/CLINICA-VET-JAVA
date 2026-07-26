package model;

public class Mascota {
    private int id;
    private String nombre;
    private String especie;   // Perro, Gato, etc.
    private String raza;
    private int edad;
    private int duenoId;      // relación con Dueno (llave foránea)

    public Mascota(int id, String nombre, String especie, String raza, int edad, int duenoId) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.duenoId = duenoId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public int getDuenoId() { return duenoId; }
    public void setDuenoId(int duenoId) { this.duenoId = duenoId; }

    // Convierte el objeto a JSON manualmente (sin librerías externas)
    public String toJson() {
        return "{"
            + "\"id\":" + id + ","
            + "\"nombre\":\"" + escapar(nombre) + "\","
            + "\"especie\":\"" + escapar(especie) + "\","
            + "\"raza\":\"" + escapar(raza) + "\","
            + "\"edad\":" + edad + ","
            + "\"duenoId\":" + duenoId
            + "}";
    }

    private String escapar(String texto) {
        return texto == null ? "" : texto.replace("\"", "\\\"");
    }
}
