package es.tew.model;

import java.time.LocalDateTime;
import java.util.List;

public class HistorialEstado {
    public int id;
    public int incidencia;     // FK → Incidencia.ID
    public LocalDateTime fecha;
    public EstadoIncidencia estadoAnterior;
    public EstadoIncidencia estadoNuevo;

    public enum EstadoIncidencia {
        ABIERTA("Abierta"), // Estado inicial al crear la incidencia
        EN_PROGRESO("En progreso"), // Asignada a un técnico y en proceso de resolución
        PENDIENTE_USUARIO("Pendiente de usuario"), // Esperando información o acción por parte del usuario
        CERRADA("Cerrada"); // Incidencia resuelta y cerrada
    
        private final String nombre;
    
        EstadoIncidencia(String nombre) {
            this.nombre = nombre;
        }
    
        @Override
        public String toString() {
            return nombre;
        }

         // Static method to get enum from string
        public static EstadoIncidencia fromString(String nombre) {
            for (EstadoIncidencia estado : EstadoIncidencia.values()) {
                if (estado.nombre.equalsIgnoreCase(nombre)) {
                    return estado;
                }
            }
            throw new IllegalArgumentException("No enum constant in EstadoIncidencia with nombre " + nombre);
        }

        public static List<String> toList()
        {
            List<String> result = new java.util.ArrayList<>();
            for (EstadoIncidencia estado : EstadoIncidencia.values())
            {
                result.add(estado.toString());
            }
            return result;
        }
    }
    

    public HistorialEstado() {}

    public HistorialEstado(
        int id, int incidencia, LocalDateTime fecha,
        EstadoIncidencia estadoAnterior, EstadoIncidencia estadoNuevo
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

    public EstadoIncidencia getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(EstadoIncidencia estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    public EstadoIncidencia getEstadoNuevo() {
        return estadoNuevo;
    }

    public void setEstadoNuevo(EstadoIncidencia estadoNuevo) {
        this.estadoNuevo = estadoNuevo;
    }
    
}