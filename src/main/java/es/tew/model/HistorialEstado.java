package es.tew.model;

import java.time.LocalDateTime;

public class HistorialEstado {
    public int id;
    public int incidencia;     // FK → Incidencia.ID
    public LocalDateTime fecha;
    public String estadoAnterior;
    public String estadoNuevo;

    public HistorialEstado() {}

    public HistorialEstado(
        int id, int incidencia, LocalDateTime fecha,
        String estadoAnterior, String estadoNuevo
    ) {
        this.id = id;
        this.incidencia = incidencia;
        this.fecha = fecha;
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIncidencia() {
        return incidencia;
    }

    public void setIncidencia(int incidencia) {
        this.incidencia = incidencia;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(String estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    public String getEstadoNuevo() {
        return estadoNuevo;
    }

    public void setEstadoNuevo(String estadoNuevo) {
        this.estadoNuevo = estadoNuevo;
    }
    
}