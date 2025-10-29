package es.tew.business.Impl;

import java.util.List;
import java.util.Optional;

import es.tew.business.Interfaces.UsuarioService;
import es.tew.infrastructure.PersistenceFactory;
import es.tew.model.Usuario;

public class UsuarioServiceImpl implements UsuarioService
{
    @Override
    public Optional<Usuario> verify(Usuario data)
    {
        Usuario user = PersistenceFactory.getUsuarioDAO().getByDni(data.getDni());

        if (data == null || user == null) return Optional.empty();
        
        if (user.getPasswd().equals(data.getPasswd())) return Optional.of(user);
        
        return Optional.empty();
    }

    @Override
    public boolean exists(Usuario data) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exists'");
    }

    @Override
    public Optional<Usuario> valid(Usuario data)
    {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'verify'");
    }

    @Override
    public void save(Usuario data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getUsuarioDAO().save(data);
    }

    @Override
    public void update(Usuario data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getUsuarioDAO().update(data);
    }

    @Override
    public void delete(Usuario data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getUsuarioDAO().delete(data);
    }

    @Override
    public List<Usuario> getAll()
    {
        return PersistenceFactory.getUsuarioDAO().getAll();
    }

    @Override
    public List<Usuario> getAllTecnicos()
    {
        return PersistenceFactory.getUsuarioDAO().getAllTecnicos();
    }
}
