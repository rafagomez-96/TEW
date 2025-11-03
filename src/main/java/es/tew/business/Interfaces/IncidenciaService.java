package es.tew.business.Interfaces;

import java.util.List;
import java.util.Map;

import es.tew.model.Incidencia;
import es.tew.model.IncidenciaAgregado;
import es.tew.model.Usuario;

public interface IncidenciaService extends GenericService<Incidencia>
{    
    public List<IncidenciaAgregado> listIncidenciaByUserAccess(Usuario usuario);
    // =========================================================================
    // Estadísticas (para ADMIN)
    // =========================================================================

    /**
     * Devuelve el número de incidencias agrupadas por su estado actual.
     * Definición de "estado actual": el último ESTADO_NUEVO registrado en HISTORIALESTADOS
     * para cada incidencia (registro con FECHA máxima).
     */
    Map<String, Long> getConteoPorEstadoActual();

    /**
     * Devuelve el número de incidencias agrupadas por categoría (columna CATEGORIA en INCIDENCIAS).
     * @return Mapa categoría → conteo (no nulo; puede ser vacío).
     */
    Map<String, Long> getConteoPorCategoria();

    /**
     * Calcula el tiempo medio de resolución de incidencias cerradas.
     * Definición: media de (FECHA_CIERRE_PRIMERA_VEZ - FECHA_CREACION) para incidencias
     * que han alcanzado al menos una vez ESTADO_NUEVO = 'Cerrada' en HISTORIALESTADOS.
     * @return Tiempo medio en segundos, o null si no hay incidencias cerradas.
     */
    Double getTiempoMedioResolucion();

    /**
     * Obtiene la incidencia más antigua creada cuyo estado actual NO es 'Cerrada'.
     * El "estado actual" se determina como el último estado (por FECHA máxima) en HISTORIALESTADOS.
     * @return Entidad Incidencia, o null si todas están cerradas o no hay incidencias.
     */
    Incidencia getIncidenciaAbiertaMasAntigua();


}