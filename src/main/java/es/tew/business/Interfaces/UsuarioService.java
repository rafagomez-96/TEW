package es.tew.business.Interfaces;

import java.util.List;
import java.util.Optional;

import es.tew.model.Usuario;

public interface UsuarioService extends GenericService<Usuario>
{
    /**
     * Verifica las credenciales de un usuario y lo devuelve sin contraseña.
     * @param data Usuario con las credenciales a verificar
     * @return Optional con el usuario verificado o vacío si no se verifica
     */
    public Optional<Usuario> verify(Usuario data);

    /**
     * Obtiene una lista de usuarios por su rol.
     * @param rol Rol de los usuarios a obtener
     * @return Lista de usuarios con el rol especificado
     */
    public List<Usuario> listByRole(Usuario.Roles rol);
    
    /**
     * Guarda un usuario y genera una contraseña para él
     * @param usuario Usuario a guardar
     * @return Contraseña generada
     */
    public String saveUserAndGeneratePassword(Usuario usuario);
}
