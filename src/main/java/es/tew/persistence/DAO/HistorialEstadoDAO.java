package es.tew.persistence.DAO;

import java.util.List;

import es.tew.model.HistorialEstado;

public interface HistorialEstadoDAO extends GenericDAO<HistorialEstado> {

    List<HistorialEstado> getLatest();
    // TODO. any specific methods for HistorialEstado if needed
}
