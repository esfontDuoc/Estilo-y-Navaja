package cl.estiloynavaja.modelo;

public class Cliente extends Persona {

    public Cliente(String nombre, String telefono) {
        super(nombre, telefono);
    }

    @Override
    public String obtenerTipo() {
        return "Cliente";
    }
}
