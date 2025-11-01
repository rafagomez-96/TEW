package es.tew.persistence.DAO;

import java.util.List;
import java.util.Optional;

import es.tew.model.Usuario;

public interface UsuarioDAO extends GenericDAO<Usuario>
{
    /**
     * Obtiene todos los usuarios con un rol específico
     * @param rol Rol del usuario
     * @return Lista de usuarios con el rol especificado
     */
    public List<Usuario> getByRole(Usuario.Roles rol);

    /**
     * Obtiene un usuario por su DNI y contraseña
     * @param dni DNI del usuario
     * @param password Contraseña del usuario
     * @return Optional con el usuario si se encuentra, vacío en caso contrario
     */
    public Optional<Usuario> getByDniAndPassword(String dni, String password);
}
