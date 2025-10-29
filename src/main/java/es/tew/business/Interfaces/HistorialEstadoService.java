package es.tew.business.Interfaces;

import java.util.List;

import es.tew.model.HistorialEstado;

public interface HistorialEstadoService extends GenericService<HistorialEstado>
{
    // TODO. Add specific methods if needed
    List<HistorialEstado> getLatest();
}
