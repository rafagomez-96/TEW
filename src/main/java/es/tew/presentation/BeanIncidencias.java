package es.tew.presentation;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import es.tew.business.Interfaces.IncidenciaService;
import es.tew.business.Interfaces.UsuarioService;
import es.tew.infrastructure.ServiceFactory;
import es.tew.model.HistorialEstado.EstadoIncidencia;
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

    private List<IncidenciaAgregado> incidencias;
    private IncidenciaAgregado incidencia;

    private String dnitecnicoSeleccionado;
    private String estadoSeleccionado;

    private List<IncidenciaAgregado> incidenciasFiltradas;
    private List<String> estados;
    private List<Usuario> tecnicos;

    public String listar_admin() { 
        try { 
            incidencias = incidenciaService.getAllIncidenciasAgregado();
            incidenciasFiltradas = new ArrayList<>(incidencias);
            estados = EstadoIncidencia.toList();
            tecnicos = usuarioService.getAllTecnicos();
            return "exito";
        } catch (Exception e) { 
            e.printStackTrace(); 
            return "error";
        }
    }

    public void filtrarIncidencias() {
        incidenciasFiltradas = incidencias.stream()
            .filter(i -> (dnitecnicoSeleccionado == null || i.getTecnicoDni().equals(dnitecnicoSeleccionado)))
            .filter(i -> (estadoSeleccionado == null ||  i.getEstadoActual().equals(EstadoIncidencia.fromString(estadoSeleccionado))))
            .collect(Collectors.toList());
    }

    public void resetFiltros() {
        dnitecnicoSeleccionado = null;
        estadoSeleccionado = null;
        incidenciasFiltradas = new ArrayList<>(incidencias); // recarga todas las incidencias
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

    public List<IncidenciaAgregado> getIncidenciasFiltradas() {
        return incidenciasFiltradas;
    }

    public void setIncidenciasFiltradas(List<IncidenciaAgregado> incidenciasFiltradas) {
        this.incidenciasFiltradas = incidenciasFiltradas;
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
