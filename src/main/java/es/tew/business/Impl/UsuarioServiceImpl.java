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
        Usuario user = PersistenceFactory.getUsuarioDAO().getByDni(data.getDni());
        return user != null;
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
        if (exists(data)) {
            throw new IllegalArgumentException("El usuario con DNI " + data.getDni() + " ya existe.");
        }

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

    @Override
    public String generatePassword()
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
