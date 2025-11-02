package es.tew.persistence.DAO;

import java.util.List;

import es.tew.model.HistorialEstado;

public interface HistorialEstadoDAO extends GenericDAO<HistorialEstado>
{
    /**
     * Obtiene el historial de estados de una incidencia dado su id
     * @param id Id de la incidencia
     * @return Lista de HistorialEstado asociados a la incidencia
     */
    List<HistorialEstado> getByIncidenciaId(int id);

    /**
     * Obtiene el historial de estados de una incidencia dado su id, ordenados por fecha ascendente
     * @param id Id de la incidencia
     * @return Lista de HistorialEstado asociados a la incidencia, ordenados por fecha ascendente
     */
    List<HistorialEstado> getByIncidenciaIdOrderedByFecha(int id);
}
