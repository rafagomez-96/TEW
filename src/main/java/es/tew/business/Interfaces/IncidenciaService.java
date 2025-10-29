package es.tew.business.Interfaces;

import java.util.List;

import es.tew.model.Incidencia;
import es.tew.model.IncidenciaAgregado;

public interface IncidenciaService extends GenericService<Incidencia>
{    
    // TODO. Add specific methods if needed
    List<IncidenciaAgregado> getAllIncidenciasAgregado();
    public List<IncidenciaAgregado> construirAgregadoIncidencias(List<Incidencia> incidencias);
}