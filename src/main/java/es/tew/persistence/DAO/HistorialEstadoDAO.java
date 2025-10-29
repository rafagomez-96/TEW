package es.tew.persistence.DAO;

import java.util.List;

import es.tew.model.HistorialEstado;

public interface HistorialEstadoDAO extends GenericDAO<HistorialEstado>
{
    // TODO. any specific methods for HistorialEstado if needed
    List<HistorialEstado> getByIncidenciaId(int id);
    List<HistorialEstado> getByIncidenciaIdOrderedByFecha(int id);
}
