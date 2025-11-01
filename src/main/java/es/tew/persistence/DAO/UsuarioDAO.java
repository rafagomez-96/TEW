package es.tew.persistence.DAO;

import java.util.List;

import es.tew.model.Usuario;

public interface UsuarioDAO extends GenericDAO<Usuario>
{
    /**
     * Obtiene todos los usuarios con un rol específico
     * @param rol Rol del usuario
     * @return Lista de usuarios con el rol especificado
     */
    public List<Usuario> getByRole(Usuario.Roles rol);
}
