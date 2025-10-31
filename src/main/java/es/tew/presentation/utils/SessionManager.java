package es.tew.presentation.utils;

import java.util.Map;

import es.tew.model.Usuario;
import es.tew.model.Usuario.Roles;
import jakarta.faces.context.FacesContext;

public abstract class SessionManager
{
    private final static String SESSION_USER_KEY = "LOGGEDIN_USER";

    public static Usuario getSessionUser() throws Exception
    {
        Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap(); 
        Object user = session.get(SESSION_USER_KEY);
        if (user != null && user instanceof Usuario)
        {
            return (Usuario) user;
        }
        return null;
    }

    public static void setSessionUser(Usuario user) throws Exception
    { 
        Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();  
        session.put(SESSION_USER_KEY, user);
    }

    public static Roles getSessionUserRole() throws Exception
    {
        Usuario user = getSessionUser();
        if (user != null)
        {
            return user.getRol();
        }
        return null;
    }
}
