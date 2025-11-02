package es.tew.business.Impl;

import java.util.List;
import java.util.Optional;

import es.tew.business.Interfaces.ComentarioService;
import es.tew.infrastructure.PersistenceFactory;
import es.tew.model.Comentario;

public class ComentarioServiceImpl implements ComentarioService
{
    /* =======================================================================
     *  
     *  VALIDATION METHODS
     * 
     */

    @Override
    public Optional<Comentario> valid(Comentario data)
    {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'valid'");
    }

    @Override
    public boolean exists(Comentario data) {
        if (data == null) return false;
        return PersistenceFactory.getComentarioDAO()
                .getById(data.getId())
                .isPresent();
    }

    /* =======================================================================
     *  
     *  GENERIC METHODS
     * 
     */

    @Override
    public List<Comentario> listAll() { return PersistenceFactory.getComentarioDAO().getAll(); }

    /* =======================================================================
     *  
     *  SPECIFIC METHODS
     * 
     */

    // TODO: Implementar métodos específicos para Comentario si es necesario
}
