package es.tew.business.Interfaces;

import java.util.List;
import java.util.Optional;

import es.tew.model.Usuario;

public interface UsuarioService extends GenericService<Usuario>
{
    // TODO. Add specific methods if needed

    public Optional<Usuario> verify(Usuario data);
    public List<Usuario> getAllTecnicos();
    public String generatePassword();
}
