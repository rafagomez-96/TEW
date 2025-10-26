package es.tew.infrastructure;

import es.tew.business.Impl.*;
import es.tew.business.Interfaces.*;

public class ServiceFactory
{
    public static ComentarioService getComentarioService()
    { 
        return new ComentarioServiceImpl(); 
    } 

    public static HistorialEstadoService getHistorialEstadoService()
    { 
        return new HistorialEstadoServiceImpl(); 
    }

    public static IncidenciaService getIncidenciaService()
    { 
        return new IncidenciaServiceImpl(); 
    }

    public static UsuarioService getUsuarioService()
    { 
        return new UsuarioServiceImpl(); 
    }
}
