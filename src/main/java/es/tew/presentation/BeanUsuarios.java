package es.tew.presentation;

import java.util.ArrayList;
import java.util.List;

import es.tew.business.Interfaces.UsuarioService;
import es.tew.infrastructure.ServiceFactory;
import es.tew.model.Usuario;
import es.tew.model.Usuario.Roles;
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
    private Usuario nuevoUsuario;
    private List<Usuario.Roles> rolesDisponibles;
    private boolean created;
    private String errorMsg;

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
     *      FUNCIONALIDADES DE CREACION DE USUARIOS
     * 
     * ================================================================================
     * ================================================================================
     */

    public void iniciaUsuario()
    {
        nuevoUsuario = new Usuario();
        created = false;

        rolesDisponibles = new ArrayList<>();
        for (Usuario.Roles rol : Usuario.Roles.values())
        {
            if (rol != Usuario.Roles.ADMIN)
            {
                rolesDisponibles.add(rol);
            }
        }
    }

    public String salvaUsuario()
    {
        // No se pueden crear usuarios ADMIN desde la aplicacion
        if (Roles.ADMIN.equals(nuevoUsuario.getRol())) return "error";

        // Generar password si no se ha indicado ninguna
        String passwd = nuevoUsuario.getPasswd();
        if (passwd != null) return "error";

        // Comprobar si el usuario ya existe
        if(usuarioService.exists(nuevoUsuario)) return "error";
        
        passwd = usuarioService.generatePassword();
        nuevoUsuario.setPasswd(passwd);

        // Guardar el usuario
        try {
            usuarioService.save(nuevoUsuario);
            created = true;
        }
        catch (Exception e)
        { 
            e.printStackTrace();
            return "error";
        }
        return "continuar";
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

    public Usuario getNuevoUsuario() {
        return nuevoUsuario;
    }

    public void setNuevoUsuario(Usuario usuario) {
        this.nuevoUsuario = usuario;
    }

    public List<Usuario.Roles> getRolesDisponibles() {
        return rolesDisponibles;
    }

    public void setRolesDisponibles(List<Usuario.Roles> rolesDisponibles) {
        this.rolesDisponibles = rolesDisponibles;
    }

    public boolean getCreated() {
        return this.created;
    }

    public void setCreated(boolean created) {
        this.created = created;
    }
}
