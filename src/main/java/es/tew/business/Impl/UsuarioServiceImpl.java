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

        // Check credentials
        Optional<Usuario> userOpt = PersistenceFactory.getUsuarioDAO().getByDniAndPassword(data.getDni(), data.getPasswd());

        // If user not found, return empty
        if(!userOpt.isPresent()) return Optional.empty();
        
        Usuario user = userOpt.get();
        user.setPasswd(null); // Remove password before returning
        return Optional.of(user);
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
