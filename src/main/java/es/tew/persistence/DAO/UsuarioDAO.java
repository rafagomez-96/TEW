package es.tew.persistence.DAO;

import java.util.List;

import es.tew.model.Usuario;

public interface UsuarioDAO extends GenericDAO<Usuario> {
    // TODO. any specific methods for Usuario if needed
    public Usuario getByDni(String dni);
    public List<Usuario> getAllTecnicos();
}
