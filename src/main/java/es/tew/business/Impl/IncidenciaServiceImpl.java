package es.tew.business.Impl;

import java.util.List;
import java.util.Optional;

import es.tew.business.Interfaces.IncidenciaService;
import es.tew.infrastructure.PersistenceFactory;
import es.tew.model.Incidencia;

public class IncidenciaServiceImpl implements IncidenciaService
{
    @Override
    public boolean exists(Incidencia data) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exists'");
    }

    @Override
    public Optional<Incidencia> valid(Incidencia data) 
    {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'verify'");
    }

    @Override
    public void save(Incidencia data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getIncidenciaDAO().save(data);
    }

    @Override
    public void update(Incidencia data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getIncidenciaDAO().update(data);
    }

    @Override
    public void delete(Incidencia data)
    {
        //FIXME. Verificaciones previas si son necesarias
        PersistenceFactory.getIncidenciaDAO().delete(data);
    }

    @Override
    public List<Incidencia> getAll()
    {
        return PersistenceFactory.getIncidenciaDAO().getAll();
    }

    @Override
    public List<Incidencia> getOrderedByCreationDate() {
        return PersistenceFactory.getIncidenciaDAO().getOrderedByCreationDate();
    }
}
