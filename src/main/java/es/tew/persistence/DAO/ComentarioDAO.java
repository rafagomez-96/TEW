package es.tew.persistence.DAO;

import java.util.List;

import es.tew.model.Comentario;

public interface ComentarioDAO extends GenericDAO<Comentario>
{
    /**
     * Obtiene los comentarios asociados a una incidencia
     * @param id Id de la incidencia
     * @return Lista de comentarios asociados a la incidencia
     */
    List<Comentario> getByIncidenciaId(int id);
}
