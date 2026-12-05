package cl.estiloynavaja.modelo;

// clase madre: guarda los datos que comparten clientes y barberos.
public abstract class Persona {
    private String nombre;
    private String telefono;

    public Persona(String nombre, String telefono) {
        setNombre(nombre);
        setTelefono(telefono);
    }

    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }


    // metodos personales

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono es obligatorio");
        }
        this.telefono = telefono;
    }

    public abstract String obtenerTipo();
}
