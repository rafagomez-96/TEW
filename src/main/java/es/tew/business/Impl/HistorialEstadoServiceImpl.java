package es.tew.business.Impl;

import java.util.List;
import java.util.Optional;

import es.tew.business.Interfaces.HistorialEstadoService;
import es.tew.infrastructure.PersistenceFactory;
import es.tew.model.HistorialEstado;

public class HistorialEstadoServiceImpl implements HistorialEstadoService
{
    /* =======================================================================
     *  
     *  VALIDATION METHODS
     * 
     */

    @Override
    public Optional<HistorialEstado> valid(HistorialEstado data)
    {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'valid'");
    }

    @Override
    public boolean exists(HistorialEstado data) {
        if (data == null) return false;
        return PersistenceFactory.getHistorialEstadoDAO()
                .getById(data.getId())
                .isPresent();
    }

    /* =======================================================================
     *  
     *  GENERIC METHODS
     * 
     */

    @Override
    public List<HistorialEstado> listAll() { return PersistenceFactory.getHistorialEstadoDAO().getAll(); }

    /* =======================================================================
     *  
     *  SPECIFIC METHODS
     * 
     */

    // TODO: Implementar métodos específicos para HistorialEstado si es necesario
}
