package es.tew.business.Impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import es.tew.business.Interfaces.IncidenciaService;
import es.tew.infrastructure.PersistenceFactory;
import es.tew.model.HistorialEstado;
import es.tew.model.Incidencia;
import es.tew.model.IncidenciaAgregado;
import es.tew.model.Usuario;
import es.tew.model.HistorialEstado.EstadoIncidencia;

public class IncidenciaServiceImpl implements IncidenciaService
{

    /* ================================================================================
     * 
     *      OPERACIONES CRUD BASICAS
     * 
     */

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

    /* ================================================================================
     * 
     *      OPERACIONES READ AVANZADAS
     * 
     */

    @Override
    public List<IncidenciaAgregado> getAllIncidenciasAgregado()
    {
        List<Incidencia> incidencias = PersistenceFactory.getIncidenciaDAO().getAllOrderedByCreationDate();
        return construirAgregadoIncidencias(incidencias);
    }

    @Override
    public List<IncidenciaAgregado> getIncidenicasAgregadoTecnico(Usuario tecnico)
    {
        List<Incidencia> incidencias = PersistenceFactory.getIncidenciaDAO().getByTecnicoOrderedByCreationDate(tecnico.getDni());
        return construirAgregadoIncidencias(incidencias);
    }

    @Override
    public List<IncidenciaAgregado> getIncidenicasAgregadoSolicitante(Usuario solicitante)
    {
        List<Incidencia> incidencias = PersistenceFactory.getIncidenciaDAO().getBySolicitanteOrderedByCreationDate(solicitante.getDni());
        return construirAgregadoIncidencias(incidencias);
    }

    private List<IncidenciaAgregado> construirAgregadoIncidencias(List<Incidencia> incidencias)
    {
        List<IncidenciaAgregado> agregados = new LinkedList<>();

        for (Incidencia incidencia : incidencias)
        {
            // 1. Crear el agregado de la incidencia
            IncidenciaAgregado nuevo = new IncidenciaAgregado(incidencia);

            // 2. Añadir el solicitante
            if (incidencia.getSolicitante() != null)
            {
                Optional<Usuario> optUser = PersistenceFactory.getUsuarioDAO().getById(incidencia.getSolicitante());
                if (optUser.isPresent()) nuevo.setSolicitante(optUser.get());
            }
            

            // 3. Añadir el técnico (si lo tiene asignado)
            if (incidencia.getTecnico() != null)
            {
                Optional<Usuario> optUser = PersistenceFactory.getUsuarioDAO().getById(incidencia.getTecnico());
                if (optUser.isPresent()) nuevo.setTecnico(optUser.get());
            }

            // 4. Añadir los comentarios
            nuevo.setComentarios(
                PersistenceFactory.getComentarioDAO().getByIncidenciaId(incidencia.getId())
            );

            // 5. Añadir el historial de estados
            List<HistorialEstado> historial = PersistenceFactory.getHistorialEstadoDAO().getByIncidenciaIdOrderedByFecha(incidencia.getId());
            nuevo.setHistorialEstados(historial);

            // 6. Establecer el estado actual y la última modificación
            if (historial.isEmpty())
            {
                nuevo.setEstadoActual(EstadoIncidencia.ABIERTA);
                nuevo.setUltimaModificacion(incidencia.getFechaCreacion());
            } else {
                HistorialEstado latest = historial.get(historial.size() - 1);
                nuevo.setEstadoActual(latest.getEstadoNuevo());
                nuevo.setUltimaModificacion(latest.getFecha());
            }
            
            // 7. Añadir el agregado a la lista
            agregados.add(nuevo);
        }

        return agregados;
    }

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
}
