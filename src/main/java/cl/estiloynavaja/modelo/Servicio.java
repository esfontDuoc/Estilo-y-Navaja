package cl.estiloynavaja.modelo;

public class Servicio implements Calculable {
    private String nombre;
    private double precio;
    private int duracion;

    public Servicio(String nombre, double precio, int duracion) {
        setNombre(nombre);
        setPrecio(precio);
        setDuracion(duracion);
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getDuracion() { return duracion; }


    // metodos personales

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre del servicio es obligatorio");
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) throw new IllegalArgumentException("El precio debe ser mayor que cero");
        this.precio = precio;
    }

    public void setDuracion(int duracion) {
        if (duracion <= 0) throw new IllegalArgumentException("La duración debe ser mayor que cero");
        this.duracion = duracion;
    }

    @Override
    public double calcularPrecio() {
        return precio;
    }
}
