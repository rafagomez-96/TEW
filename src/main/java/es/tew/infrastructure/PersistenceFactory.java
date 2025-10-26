package es.tew.infrastructure;

import es.tew.persistence.DAO.*;
import es.tew.persistence.Impl.*;


public class PersistenceFactory
{
    public static ComentarioDAO getComentarioDAO()
    { 
        return new ComentarioDAOImpl(); 
    } 

    public static HistorialEstadoDAO getHistorialEstadoDAO()
    { 
        return new HistorialEstadosDAOImpl(); 
    }

    public static IncidenciaDAO getIncidenciaDAO()
    { 
        return new IncidenciaDAOImpl(); 
    }

    public static UsuarioDAO getUsuarioDAO()
    { 
        return new UsuarioDAOImpl(); 
    }
}