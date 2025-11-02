package es.tew.persistence.DAO;

import java.util.List;

import es.tew.model.Incidencia;

public interface IncidenciaDAO extends GenericDAO<Incidencia>
{
    /**
     * Obtiene todas las incidencias ordenadas por fecha de creación
     * @return Lista de incidencias ordenadas por fecha de creación
     */
    public List<Incidencia> getAllOrderedByCreationDate();

    /**
     * Obtiene todas las incidencias asignadas a un técnico, ordenadas por fecha de creación
     * @param dnitecnico DNI del técnico
     * @return Lista de incidencias asignadas al técnico, ordenadas por fecha de creación
     */
    public List<Incidencia> getByTecnicoOrderedByCreationDate(String dnitecnico);

    /**
     * Obtiene todas las incidencias solicitadas por un solicitante, ordenadas por fecha de creación
     * @param dniesolicitante DNI del solicitante
     * @return Lista de incidencias solicitadas por el solicitante, ordenadas por fecha de creación
     */
    public List<Incidencia> getBySolicitanteOrderedByCreationDate(String dniesolicitante);
}
