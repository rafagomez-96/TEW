package es.tew.business.Interfaces;

import java.util.List;

import es.tew.model.Incidencia;

public interface IncidenciaService extends GenericService<Incidencia>
{
    List<Incidencia> getOrderedByCreationDate();
    // TODO. Add specific methods if needed
}