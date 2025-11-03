package es.tew.business.Impl;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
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

    /* =======================================================================
     *  
     *  VALIDATION METHODS
     * 
    */

    @Override
    public Optional<Incidencia> valid(Incidencia data)
    {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'valid'");
    }

    @Override
    public boolean exists(Incidencia data) {
        if (data == null) return false;
        return PersistenceFactory.getIncidenciaDAO()
                .getById(data.getId())
                .isPresent();
    }

    /* =======================================================================
     *  
     *  GENERIC METHODS
     * 
    */

     @Override
     public List<Incidencia> listAll() { return PersistenceFactory.getIncidenciaDAO().getAll(); }
 
     /* =======================================================================
      *  
      *  SPECIFIC METHODS
      * 
    */

    @Override
    public List<IncidenciaAgregado> listIncidenciaByUserAccess(Usuario usuario)
    {
        if (usuario == null) return new LinkedList<>();

        List<Incidencia> incidencias;
        switch (usuario.rol)
        {
            case ADMIN:
                incidencias = PersistenceFactory.getIncidenciaDAO().getAllOrderedByCreationDate();
                break;
            case TECNICO:
                incidencias = PersistenceFactory.getIncidenciaDAO().getByTecnicoOrderedByCreationDate(usuario.getDni());
                break;
            case USER:
                incidencias = PersistenceFactory.getIncidenciaDAO().getBySolicitanteOrderedByCreationDate(usuario.getDni());
                break;
            default:
                incidencias = new LinkedList<>();
                break;
        }

        return construirAgregadoIncidencias(incidencias);
    }

    /* =======================================================================
     *  
     *  ESTADÍSTICAS (para ADMIN)
     *  Nota: Delegamos en IncidenciaDAO y retornamos estructuras listas para UI.
     *  Añadir comentarios ilustrativos e intuitivos en todas las partes modificadas/añadidas.
     * 
    */

    @Override
    public Map<String, Long> getConteoPorEstadoActual() {
        // Delegación directa al DAO; si fuese null, devolvemos un mapa inmutable vacío para evitar NPE en la UI.
        Map<String, Long> res = PersistenceFactory.getIncidenciaDAO().getNumeroIncidenciasPorEstado();
        return res != null ? res : Map.of();
    }

    @Override
    public Map<String, Long> getConteoPorCategoria() {
        // Conteo de incidencias por categoría (INCIDENCIAS.CATEGORIA)
        Map<String, Long> res = PersistenceFactory.getIncidenciaDAO().getNumeroIncidenciasPorCategoria();
        return res != null ? res : Map.of();
    }
    
    @Override
    public Double getTiempoMedioResolucion() {
        // Media del tiempo de resolución en segundos; puede devolver null si no hay incidencias cerradas
        return PersistenceFactory.getIncidenciaDAO().getTiempoMedioResolucion();
    }

    @Override
    public Incidencia getIncidenciaAbiertaMasAntigua() {
        // Incidencia cuya FECHA_CREACION es mínima entre las que no están cerradas (estado actual != 'Cerrada')
        return PersistenceFactory.getIncidenciaDAO().getIncidenciaMasAntiguaSinResolver();
    }

    /* =======================================================================
     *  
     *  AUXILIARY LOGIC
     * 
    */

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
}