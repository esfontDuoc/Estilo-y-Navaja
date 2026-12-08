package cl.estiloynavaja.modelo;

public class Barbero extends Persona {
    private String especialidad;

    public Barbero(String nombre, String telefono, String especialidad)
    { super(nombre, telefono);
        setEspecialidad(especialidad); }

    // metodos personales

    public String getEspecialidad() { return especialidad; }

    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad es obligatoria");
        }
        this.especialidad = especialidad;
    }

    @Override
    public String obtenerTipo() {
        return "Barbero";
    }
}
