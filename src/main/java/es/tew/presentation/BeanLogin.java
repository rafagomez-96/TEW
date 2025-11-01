package es.tew.presentation;

import java.io.Serializable;
import java.util.Optional;
import java.util.ResourceBundle;

import es.tew.business.Interfaces.UsuarioService;
import es.tew.infrastructure.ServiceFactory;
import es.tew.model.Usuario;
import es.tew.presentation.utils.SessionManager;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("beanLogin") 
@SessionScoped 
public class BeanLogin implements Serializable
{
    private final UsuarioService userService = ServiceFactory.getUsuarioService(); 
    private Usuario user = new Usuario();

    public void iniciaUser() { 
        user = new Usuario(); 
    }

    /* ================================================================================
     * 
     *      LOGIN Y LOGOUT
     * 
     */

    public String login()
    { 
        try { 
            Optional<Usuario> fromService = userService.verify(user);

            if (fromService.isEmpty())
            { 
                FacesContext jsfCtx = FacesContext.getCurrentInstance();  
                ResourceBundle bundle = jsfCtx.getApplication().getResourceBundle(jsfCtx, "msgs"); 
                FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_WARN, bundle.getString("login_error"), null);  
                jsfCtx.addMessage(null, msg);

                System.out.println("Login failed for user: " + user.getDni()); //DEBUG
                return "login"; 
            }

            user = fromService.get(); 
            SessionManager.setSessionUser(user);

            System.out.println("Login success for user: " + user.getDni() + " | Outcome: " + user.getRol()); //DEBUG
            return user.getRol().toString();

        } catch (Exception e) {
            System.err.println(e.getMessage());
            return "error"; 
        }
    }

    public String logout() { 
        try { 
            SessionManager.setSessionUser(null);  
            return "logout"; 
        } catch (Exception e) { 
            System.err.println(e.getMessage());
            return "error"; 
        }
    }

    public String goToHome()
    {
        try
        {
            Usuario currentUser = SessionManager.getSessionUser();
            if (currentUser == null) return "login";
            return currentUser.getRol().toString();
        }
        catch (Exception e)
        {
            System.err.println(e.getMessage());
            return "error";
        }
    }

    /* ================================================================================
     * 
     *      COMPROBACIONES
     * 
     */

    public boolean isLogged()
    {
        try
        {
            return SessionManager.getSessionUser() != null; 
        }
        catch (Exception e) { return false; }
    }

    public boolean isRolAdmin()
    {
        try
        {
            return SessionManager.getSessionUserRole() == Usuario.Roles.ADMIN; 
        }
        catch (Exception e) { return false; }
    }

    public boolean isRolTecnico()
    {
        try
        {
            return SessionManager.getSessionUserRole() == Usuario.Roles.TECNICO; 
        }
        catch (Exception e) { return false; }
    }

    public boolean isRolUsuario()
    {
        try
        {
            return SessionManager.getSessionUserRole() == Usuario.Roles.USER; 
        }
        catch (Exception e) { return false; }
    }

    /* ================================================================================
     * 
     *      GETTERS & SETTERS
     * 
     */

    public Usuario getUser() { 
        return user; 
    }

    public void setUser(Usuario user) { 
        this.user = user; 
    }
}