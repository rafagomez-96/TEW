package es.tew.persistence.DAO;

import java.util.List;

import es.tew.model.Incidencia;

public interface IncidenciaDAO extends GenericDAO<Incidencia>
{
    public List<Incidencia> getAllOrderedByCreationDate();
    public List<Incidencia> getByTecnicoOrderedByCreationDate(String dnitecnico);
    public List<Incidencia> getBySolicitanteOrderedByCreationDate(String dniesolicitante);
}
