package es.tew.business.Impl;

import java.util.List;
import java.util.Optional;

import es.tew.business.Interfaces.UsuarioService;
import es.tew.infrastructure.PersistenceFactory;
import es.tew.model.Usuario;

public class UsuarioServiceImpl implements UsuarioService
{

    /* =======================================================================
     *  
     *  VALIDATION METHODS
     * 
     */

    @Override
    public Optional<Usuario> valid(Usuario data)
    {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'valid'");
    }

    @Override
    public boolean exists(Usuario data) {
        if (data == null) return false;
        return PersistenceFactory.getUsuarioDAO()
                .getById(data.getDni())
                .isPresent();
    }

    /* =======================================================================
     *  
     *  GENERIC METHODS
     * 
     */

    @Override
    public List<Usuario> listAll() { return PersistenceFactory.getUsuarioDAO().getAll(); }

    /* =======================================================================
     *  
     *  SPECIFIC METHODS
     * 
     */

    @Override
    public Optional<Usuario> verify(Usuario data) {
        if (data == null) return Optional.empty();

        Optional<Usuario> userOpt = PersistenceFactory.getUsuarioDAO().getById(data.getDni());
        if (userOpt.isEmpty()) return Optional.empty();

        Usuario user = userOpt.get();
        if (user.getPasswd().equals(data.getPasswd())) {
            return Optional.of(user);
        }

        return Optional.empty();
    }
    

    @Override
    public List<Usuario> listByRole(Usuario.Roles rol)
    {
        return PersistenceFactory.getUsuarioDAO().getByRole(rol);
    }

    public String saveUserAndGeneratePassword(Usuario usuario)
    {
        if (usuario == null) throw new IllegalArgumentException("El usuario no puede ser nulo");

        String generatedPassword = generatePassword();
        usuario.setPasswd(generatedPassword);

        PersistenceFactory.getUsuarioDAO().save(usuario);

        return generatedPassword;
    }


    
    /* =======================================================================
     *  
     *  AUXILIARY LOGIC
     * 
     */

    private String generatePassword()
    {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        int longitud = 8;

        StringBuilder psswd = new StringBuilder();
        for (int i = 0; i < longitud; i++)
        {
            int index = (int) (Math.random() * caracteres.length());
            psswd.append(caracteres.charAt(index));
        }

        return psswd.toString();
    }
}
