package es.tew.presentation;

import java.util.List;

import es.tew.business.Interfaces.UsuarioService;
import es.tew.infrastructure.ServiceFactory;
import es.tew.model.IncidenciaAgregado;
import es.tew.model.Usuario;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("beanUsuarios") 
@SessionScoped
public class BeanUsuarios implements java.io.Serializable
{
    // Servicios
    private final UsuarioService usuarioService = ServiceFactory.getUsuarioService();

    // Listado
    private List<Usuario> usuarios;

    // Crear
    private IncidenciaAgregado usuario;

    /* ================================================================================
     * ================================================================================
     * 
     *      FUNCIONALIDADES DEL LISTADO DE USUARIOS
     * 
     * ================================================================================
     * ================================================================================
     */

    public String listarUsuarios()
    {
        try
        {
            usuarios = usuarioService.getAll();
            return "exito";
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return "error";
        }
    }

    /* ================================================================================
     * ================================================================================
     * 
     *      GETTERS & SETTERS
     * 
     * ================================================================================
     * ================================================================================
     */

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public IncidenciaAgregado getUsuario() {
        return usuario;
    }

    public void setUsuario(IncidenciaAgregado usuario) {
        this.usuario = usuario;
    }

}
