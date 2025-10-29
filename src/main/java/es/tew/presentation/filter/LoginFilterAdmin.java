package es.tew.presentation.filter;

import java.io.IOException;

import es.tew.model.Usuario;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.DispatcherType;

@WebFilter(  
    dispatcherTypes = { DispatcherType.REQUEST },   
    urlPatterns = { "/restricted/admin/*" },   
    initParams = {   
        @WebInitParam(name = "LoginPath", value = "/login.xhtml"),
        @WebInitParam(name = "403Path", value = "/error/403.xhtml") 
})

public class LoginFilterAdmin implements Filter {

    private FilterConfig config = null; 

    public void init(FilterConfig fConfig) throws ServletException { 
        config = fConfig; 
    }

    @Override 
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
        throws IOException, ServletException
    {

        if (!(request instanceof HttpServletRequest)) { 
            chain.doFilter(request, response); 
            return; 
        }

        HttpSession session = ((HttpServletRequest) request).getSession(); 

        Usuario user = (Usuario) session.getAttribute("LOGGEDIN_USER");

        if (user == null) { 
            String loginForm = config.getInitParameter("LoginPath"); 
            ((HttpServletResponse) response).sendRedirect(((HttpServletRequest) request).getContextPath() + loginForm); 
            return; 
        }

        if (!Usuario.Roles.ADMIN.equals(user.getRol())) { 
            String accessDenied = config.getInitParameter("403Path"); 
            ((HttpServletResponse) response).sendRedirect(((HttpServletRequest) request).getContextPath() + accessDenied); 
            return; 
        }

        chain.doFilter(request, response); 
    }
     public void destroy() { 
    }
} 