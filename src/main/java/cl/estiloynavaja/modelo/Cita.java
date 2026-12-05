package cl.estiloynavaja.modelo;

import java.time.LocalDateTime;

public class Cita {
    private Cliente cliente;
    private Barbero barbero;
    private Servicio servicio;
    private LocalDateTime fecha;
    private EstadoCita estado;

    public Cita(Cliente cliente, Barbero barbero, Servicio servicio, LocalDateTime fecha) {
        this.cliente = cliente;
        this.barbero = barbero;
        this.servicio = servicio;
        this.fecha = fecha;
        this.estado = EstadoCita.PENDIENTE;
    }

    public Cliente getCliente() { return cliente; }
    public Barbero getBarbero() { return barbero; }
    public Servicio getServicio() { return servicio; }
    public LocalDateTime getFecha() { return fecha; }
    public EstadoCita getEstado() { return estado; }

    // metodos personales

    public void setEstado(EstadoCita estado) { this.estado = estado; }
}
