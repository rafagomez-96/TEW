package es.tew.presentation;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import es.tew.business.Interfaces.IncidenciaService;
import es.tew.business.Interfaces.UsuarioService;
import es.tew.infrastructure.ServiceFactory;
import es.tew.model.HistorialEstado.EstadoIncidencia;
import es.tew.presentation.utils.SessionManager;
import es.tew.model.IncidenciaAgregado;
import es.tew.model.Usuario;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("beanIncidencias") 
@SessionScoped 
public class BeanIncidencias implements java.io.Serializable
{
    private final IncidenciaService incidenciaService = ServiceFactory.getIncidenciaService(); 
    private final UsuarioService usuarioService = ServiceFactory.getUsuarioService();

    private List<IncidenciaAgregado> incidencias; // Incidencias enviadas al cliente (listado)
    private List<IncidenciaAgregado> incidenciasMostradas; // Incidencias mostradas en la vista (listado)
    private IncidenciaAgregado incidencia; // Incidencia seleccionada (detalle)

    private String dnitecnicoSeleccionado;
    private String estadoSeleccionado;

    private List<String> estados;
    private List<Usuario> tecnicos;

    public String listar_incidencias()
    { 
        try
        {
            switch (SessionManager.getSessionUserRole())
            {
                case ADMIN:   return listar_admin();
                case TECNICO: return listar_tecnico();
                case USER:    return listar_usuario();
                default:      return "error";
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return "error";
        }
        
    }

    /* ================================================================================
     * 
     *      FUNCIONALIDADES DEL USUARIO
     * 
     */

    public String listar_usuario()
    { 
        try { 
            incidencias = incidenciaService.getIncidenicasAgregadoSolicitante(SessionManager.getSessionUser());
            incidenciasMostradas = incidencias;
            return "exito";
        } catch (Exception e) { 
            e.printStackTrace(); 
            return "error";
        }
    }


    /* ================================================================================
     * 
     *      FUNCIONALIDADES DEL TECNICO
     * 
     */

    private String listar_tecnico()
    { 
        try { 
            incidencias = incidenciaService.getIncidenicasAgregadoTecnico(SessionManager.getSessionUser());
            incidenciasMostradas = incidencias;
            return "exito";
        } catch (Exception e) { 
            e.printStackTrace(); 
            return "error";
        }
    }

    /* ================================================================================
     * 
     *      FUNCIONALIDADES DEL ADMIN
     * 
     */

    private String listar_admin()
    { 
        try { 
            incidencias = incidenciaService.getAllIncidenciasAgregado();
            incidenciasMostradas = new ArrayList<>(incidencias);
            estados = EstadoIncidencia.toList();
            tecnicos = usuarioService.getAllTecnicos();
            return "exito";
        } catch (Exception e) { 
            e.printStackTrace(); 
            return "error";
        }
    }

    public void filtrarIncidencias()
    {
        incidenciasMostradas = incidencias.stream()
            .filter(i -> (dnitecnicoSeleccionado == null || i.getTecnicoDni().equals(dnitecnicoSeleccionado)))
            .filter(i -> (estadoSeleccionado == null ||  i.getEstadoActual().equals(EstadoIncidencia.fromString(estadoSeleccionado))))
            .collect(Collectors.toList());
    }

    public void resetFiltros()
    {
        dnitecnicoSeleccionado = null;
        estadoSeleccionado = null;
        incidenciasMostradas = new ArrayList<>(incidencias); // recarga todas las incidencias
    }


    /* ================================================================================
     * 
     *      GETTERS & SETTERS
     * 
     */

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

    public String getDnitecnicoSeleccionado() {
        return dnitecnicoSeleccionado;
    }

    public void setDnitecnicoSeleccionado(String dnitecnicoSeleccionado) {
        this.dnitecnicoSeleccionado = dnitecnicoSeleccionado;
    }

    public String getEstadoSeleccionado() {
        return estadoSeleccionado;
    }

    public void setEstadoSeleccionado(String estadoSeleccionado) {
        this.estadoSeleccionado = estadoSeleccionado;
    }

    public List<IncidenciaAgregado> getIncidenciasMostradas() {
        return incidenciasMostradas;
    }

    public void setIncidenciasMostradas(List<IncidenciaAgregado> incidenciasFiltradas) {
        this.incidenciasMostradas = incidenciasFiltradas;
    }

    public List<String> getEstados() {
        return estados;
    }

    public void setEstados(List<String> estados) {
        this.estados = estados;
    }

    public List<Usuario> getTecnicos() {
        return tecnicos;
    }

    public void setTecnicos(List<Usuario> tecnicos) {
        this.tecnicos = tecnicos;
    }
}
