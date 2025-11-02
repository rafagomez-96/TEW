package es.tew.business.Interfaces;

import java.util.List;

import es.tew.model.Incidencia;
import es.tew.model.IncidenciaAgregado;
import es.tew.model.Usuario;

public interface IncidenciaService extends GenericService<Incidencia>
{    
    public List<IncidenciaAgregado> listIncidenciaByUserAccess(Usuario usuario);
}