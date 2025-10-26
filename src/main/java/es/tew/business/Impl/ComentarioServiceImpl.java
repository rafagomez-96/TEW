package es.tew.business.Impl;

import java.util.List;
import java.util.Optional;

import es.tew.business.Interfaces.ComentarioService;
import es.tew.infrastructure.PersistenceFactory;
import es.tew.model.Comentario;

public class ComentarioServiceImpl implements ComentarioService
{
    @Override
    public boolean exists(Comentario data) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exists'");
    }

    @Override
    public Optional<Comentario> verify(Comentario data)
    {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'verify'");
    }

    @Override
    public void save(Comentario data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getComentarioDAO().save(data);
    }

    @Override
    public void update(Comentario data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getComentarioDAO().update(data);
    }

    @Override
    public void delete(Comentario data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getComentarioDAO().delete(data);
    }

    @Override
    public List<Comentario> getAll()
    {
        return PersistenceFactory.getComentarioDAO().getAll();
    }
}
