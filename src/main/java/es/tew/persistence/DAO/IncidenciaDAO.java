package es.tew.persistence.DAO;

import java.util.List;
import java.util.Map;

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

    //Ahora vamos a añadir los métodos necesarios para las estadisticas

       /**
     * Devuelve el número de incidencias agrupadas por su estado actual.
     * @return Un mapa donde la clave es el estado y el valor es el número de incidencias.
     */
    Map<String, Long> getNumeroIncidenciasPorEstado();

    /**
     * Devuelve el número de incidencias agrupadas por categoría.
     * @return Un mapa donde la clave es la categoría y el valor es el número de incidencias.
     */
    Map<String, Long> getNumeroIncidenciasPorCategoria();

    /**
     * Calcula el tiempo medio de resolución de las incidencias cerradas (en segundos).
     * @return El tiempo medio en segundos, o null si no hay incidencias cerradas.
     */
    Double getTiempoMedioResolucion();

    /**
     * Encuentra la incidencia más antigua que todavía no ha sido resuelta.
     * @return La entidad Incidencia más antigua sin resolver, o null si no hay ninguna.
     */
    Incidencia getIncidenciaMasAntiguaSinResolver();

}
