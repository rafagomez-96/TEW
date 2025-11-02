package es.tew.presentation;

import java.util.List;

import es.tew.business.Interfaces.*;
import es.tew.infrastructure.ServiceFactory;
import es.tew.model.*;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("beanTest") 
@SessionScoped 
public class BeanTest implements java.io.Serializable
{
    private final ComentarioService comentarioService = ServiceFactory.getComentarioService();
    private final HistorialEstadoService historialEstadoService = ServiceFactory.getHistorialEstadoService();
    private final IncidenciaService incidenciaService = ServiceFactory.getIncidenciaService();
    private final UsuarioService usuarioService = ServiceFactory.getUsuarioService();

    private List<Comentario> comentarios; 
    private List<HistorialEstado> historialEstados;
    private List<Incidencia> incidencias;
    private List<Usuario> usuarios;


    public String listado() { 
        try { 
            comentarios = comentarioService.listAll();
            historialEstados = historialEstadoService.listAll();
            incidencias = incidenciaService.listAll();
            usuarios = usuarioService.listAll();
            return "exito"; 
        } catch (Exception e) { 
            e.printStackTrace(); 
            return "error"; 
        }
    }


    public List<Comentario> getComentarios() {
        return comentarios;
    }


    public void setComentarios(List<Comentario> comentarios) {
        this.comentarios = comentarios;
    }


    public List<HistorialEstado> getHistorialEstados() {
        return historialEstados;
    }


    public void setHistorialEstados(List<HistorialEstado> historialEstados) {
        this.historialEstados = historialEstados;
    }


    public List<Incidencia> getIncidencias() {
        return incidencias;
    }


    public void setIncidencias(List<Incidencia> incidencias) {
        this.incidencias = incidencias;
    }


    public List<Usuario> getUsuarios() {
        return usuarios;
    }


    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }
}
