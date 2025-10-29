package es.tew.persistence.DAO;

import java.util.List;

import es.tew.model.Incidencia;

public interface IncidenciaDAO extends GenericDAO<Incidencia> {

    List<Incidencia> getOrderedByCreationDate();
    // TODO. any specific methods for Incidencia if needed
}
