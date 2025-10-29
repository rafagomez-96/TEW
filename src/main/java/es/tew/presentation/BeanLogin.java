package es.tew.presentation;

import java.io.Serializable;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;

import es.tew.business.Interfaces.UsuarioService;
import es.tew.infrastructure.ServiceFactory;
import es.tew.model.Usuario;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("beanLogin") 
@SessionScoped 
public class BeanLogin implements Serializable {
    private final UsuarioService userService = ServiceFactory.getUsuarioService(); 
    private Usuario user = new Usuario(); 

    public Usuario getUser() { 
        return user; 
    }

    public void setUser(Usuario user) { 
        this.user = user; 
    }

    public void iniciaUser() { 
        user = new Usuario(); 
    }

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
            Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();  
            session.put("LOGGEDIN_USER", user);

            System.out.println("Login success for user: " + user.getDni() + " | Outcome: " + user.getRol()); //DEBUG
            return user.getRol().toString();

        } catch (Exception e) {
            System.err.println(e.getMessage());
            return "error"; 
        }
    }

    public String logout() { 
        try { 
            Map<String, Object> session = 
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap();  
            session.put("LOGGEDIN_USER", null);  
            return "logout"; 
        } catch (Exception e) { 
            System.err.println(e.getMessage());
            return "error"; 
        }
    }

    public boolean isLogged() { 
        Map<String, Object> session = 
        FacesContext.getCurrentInstance().getExternalContext().getSessionMap();  
        return session.getOrDefault("LOGGEDIN_USER", null) != null; 
    }
}