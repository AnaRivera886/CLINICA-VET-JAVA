package model;

public class Veterinario extends Persona {
    private String especialidad;

    public Veterinario(int id, String nombre, String telefono, String especialidad) {
        super(id, nombre, telefono);
        this.especialidad = especialidad;
    }

    @Override
    public String getRol() {
        return "Veterinario";
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
}
