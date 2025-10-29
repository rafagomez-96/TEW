package es.tew.business.Impl;

import java.util.List;
import java.util.Optional;

import es.tew.business.Interfaces.HistorialEstadoService;
import es.tew.infrastructure.PersistenceFactory;
import es.tew.model.HistorialEstado;

public class HistorialEstadoServiceImpl implements HistorialEstadoService
{
    @Override
    public boolean exists(HistorialEstado data) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exists'");
    }

    @Override
    public Optional<HistorialEstado> valid(HistorialEstado data)
    {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'verify'");
    }

    @Override
    public void save(HistorialEstado data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getHistorialEstadoDAO().save(data);
    }

    @Override
    public void update(HistorialEstado data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getHistorialEstadoDAO().update(data);
    }

    @Override
    public void delete(HistorialEstado data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getHistorialEstadoDAO().delete(data);
    }

    @Override
    public List<HistorialEstado> getAll()
    {
        return PersistenceFactory.getHistorialEstadoDAO().getAll();
    }

    @Override
    public List<HistorialEstado> getLatest() {
        return PersistenceFactory.getHistorialEstadoDAO().getLatest();
    }
}
