package es.tew.model;

import java.time.LocalDateTime;

public class Comentario {
    public int id;
    public int incidencia;    // FK → Incidencia.ID
    public String autor;      // FK → Usuario.DNI
    public LocalDateTime fecha;
    public String mensaje;

    public Comentario() {}

    public Comentario(int id, int incidencia, String autor, LocalDateTime fecha, String mensaje)
    {
        this.id = id;
        this.incidencia = incidencia;
        this.autor = autor;
        this.fecha = fecha;
        this.mensaje = mensaje;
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

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    
}