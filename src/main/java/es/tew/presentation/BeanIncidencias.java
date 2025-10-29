package es.tew.presentation;

import java.util.List;

import es.tew.business.Interfaces.IncidenciaService;
import es.tew.infrastructure.ServiceFactory;
import es.tew.model.IncidenciaAgregado;
import jakarta.enterprise.context.SessionScoped; 
import jakarta.inject.Named;

@Named("beanIncidencias") 
@SessionScoped 
public class BeanIncidencias implements java.io.Serializable
{
    private final IncidenciaService incidenciaService = ServiceFactory.getIncidenciaService(); 

    private List<IncidenciaAgregado> incidencias;
    private IncidenciaAgregado incidencia;

    public String listar_admin() { 
        try { 
            incidencias = incidenciaService.getAllIncidenciasAgregado();
            return "exito";
        } catch (Exception e) { 
            e.printStackTrace(); 
            return "error";
        }
    }

    public IncidenciaService getIncidenciaService() {
        return incidenciaService;
    }

    public List<IncidenciaAgregado> getIncidencias() {
        return incidencias;
    }

    public void setIncidencias(List<IncidenciaAgregado> incidencias) {
        this.incidencias = incidencias;
    }

    public IncidenciaAgregado getIncidencia() {
        return incidencia;
    }

    public void setIncidencia(IncidenciaAgregado incidencia) {
        this.incidencia = incidencia;
    }
}
