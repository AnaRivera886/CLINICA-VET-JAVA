package model;

public class Dueno extends Persona {

    public Dueno(int id, String nombre, String telefono) {
        super(id, nombre, telefono);
    }

    @Override
    public String getRol() {
        return "Dueño";
    }
}
