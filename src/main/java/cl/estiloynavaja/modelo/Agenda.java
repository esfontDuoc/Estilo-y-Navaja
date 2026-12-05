package cl.estiloynavaja.modelo;

import java.util.ArrayList;
import java.util.List;

// administra las citas temporalmente en memoria
public class Agenda {
    private final List<Cita> citas = new ArrayList<>();

// metodos personales

    public void agregarCita(Cita cita) {
        if (cita == null) throw new IllegalArgumentException("La cita no puede ser nula");
        citas.add(cita);
    }

    public List<Cita> getCitas() {
        return citas;
    }
}
