package es.tew.presentation;

import java.util.List;

import es.tew.business.Interfaces.IncidenciaService;
import es.tew.infrastructure.ServiceFactory;
import es.tew.model.Incidencia;
import jakarta.enterprise.context.SessionScoped; 
import jakarta.inject.Named; 

@Named("beanIncidencias") 
@SessionScoped 
public class BeanIncidencias implements java.io.Serializable
{
    private final IncidenciaService incidenciaService = ServiceFactory.getIncidenciaService(); 
    private List<Incidencia> incidencias; 
    private Incidencia incidencia; 

    public void iniciaIncidencia() { 
        incidencia = new Incidencia();
    }

    public String listar_admin() { 
        try { 
            incidencias = incidenciaService.getAll(); 
            return "exito"; 
        } catch (Exception e) { 
            e.printStackTrace(); 
            return "error"; 
        }
    }

    public List<Incidencia> getIncidencias() {
        return incidencias;
    }

    public void setIncidencias(List<Incidencia> incidencias) {
        this.incidencias = incidencias;
    }

    public Incidencia getIncidencia() {
        return incidencia;
    }

    public void setIncidencia(Incidencia incidencia) {
        this.incidencia = incidencia;
    }
}
