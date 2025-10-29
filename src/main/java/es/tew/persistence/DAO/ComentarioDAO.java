package es.tew.persistence.DAO;

import java.util.List;

import es.tew.model.Comentario;

public interface ComentarioDAO extends GenericDAO<Comentario>
{
    // TODO. any specific methods for Comentario if needed
    List<Comentario> getByIncidenciaId(int id);
}
