package es.tew.model;

import java.time.LocalDateTime;
import java.util.List;

import es.tew.model.HistorialEstado.EstadoIncidencia;
import es.tew.model.Usuario.Roles;

public class IncidenciaAgregado {

    /* Campos Incidencia */
    public int id;
    public String titulo;
    public String descripcion;
    public LocalDateTime fechaCreacion;
    public String categoria;

    /* Campos Solicitante */
    public String solicitanteDni;
    public String solicitantePasswd;
    public Roles solicitanteRol;
    public String solicitanteNombre;
    public String solicitanteApellidos;

    /* Campos Tecnico */
    public String tecnicoDni;
    public String tecnicoPasswd;
    public Roles tecnicoRol;
    public String tecnicoNombre;
    public String tecnicoApellidos;

    /* Asociados */
    public List<Comentario> comentarios;
    public List<HistorialEstado> historialEstados;
    public EstadoIncidencia estadoActual;
    public LocalDateTime ultimaModificacion;

    /* Constructores */
    public IncidenciaAgregado() {}

    public IncidenciaAgregado(Incidencia incidencia)
    {
        this.id = incidencia.getId();
        this.titulo = incidencia.getTitulo();
        this.descripcion = incidencia.getDescripcion();
        this.fechaCreacion = incidencia.getFechaCreacion();
        this.categoria = incidencia.getCategoria();
    }

    public IncidenciaAgregado(IncidenciaAgregado incidencia)
    {
        this.id = incidencia.getId();
        this.titulo = incidencia.getTitulo();
        this.descripcion = incidencia.getDescripcion();
        this.fechaCreacion = incidencia.getFechaCreacion();
        this.categoria = incidencia.getCategoria();

        this.solicitanteDni = incidencia.getSolicitanteDni();
        this.solicitantePasswd = incidencia.getSolicitantePasswd();
        this.solicitanteRol = incidencia.getSolicitanteRol();
        this.solicitanteNombre = incidencia.getSolicitanteNombre();
        this.solicitanteApellidos = incidencia.getSolicitanteApellidos();

        this.tecnicoDni = incidencia.getTecnicoDni();
        this.tecnicoPasswd = incidencia.getTecnicoPasswd();
        this.tecnicoRol = incidencia.getTecnicoRol();
        this.tecnicoNombre = incidencia.getTecnicoNombre();
        this.tecnicoApellidos = incidencia.getTecnicoApellidos();

        this.comentarios = incidencia.getComentarios();
        this.historialEstados = incidencia.getHistorialEstados();
        this.estadoActual = incidencia.getEstadoActual();
        this.ultimaModificacion = incidencia.getUltimaModificacion();
    }

    /* Métodos */
    public void setSolicitante(Usuario solicitante)
    {
        this.solicitanteDni = solicitante.getDni();
        this.solicitantePasswd = solicitante.getPasswd();
        this.solicitanteRol = solicitante.getRol();
        this.solicitanteNombre = solicitante.getNombre();
        this.solicitanteApellidos = solicitante.getApellidos();
    }

    public void setTecnico(Usuario tecnico)
    {
        this.tecnicoDni = tecnico.getDni();
        this.tecnicoPasswd = tecnico.getPasswd();
        this.tecnicoRol = tecnico.getRol();
        this.tecnicoNombre = tecnico.getNombre();
        this.tecnicoApellidos = tecnico.getApellidos();
    }


    /* Getters y Setters */
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public String getSolicitanteDni() {
        return solicitanteDni;
    }
    public void setSolicitanteDni(String solicitanteDni) {
        this.solicitanteDni = solicitanteDni;
    }
    public String getSolicitantePasswd() {
        return solicitantePasswd;
    }
    public void setSolicitantePasswd(String solicitantePasswd) {
        this.solicitantePasswd = solicitantePasswd;
    }
    public Roles getSolicitanteRol() {
        return solicitanteRol;
    }
    public void setSolicitanteRol(Roles solicitanteRol) {
        this.solicitanteRol = solicitanteRol;
    }
    public String getSolicitanteNombre() {
        return solicitanteNombre;
    }
    public void setSolicitanteNombre(String solicitanteNombre) {
        this.solicitanteNombre = solicitanteNombre;
    }
    public String getSolicitanteApellidos() {
        return solicitanteApellidos;
    }
    public void setSolicitanteApellidos(String solicitanteApellidos) {
        this.solicitanteApellidos = solicitanteApellidos;
    }
    public String getTecnicoDni() {
        return tecnicoDni;
    }
    public void setTecnicoDni(String tecnicoDni) {
        this.tecnicoDni = tecnicoDni;
    }
    public String getTecnicoPasswd() {
        return tecnicoPasswd;
    }
    public void setTecnicoPasswd(String tecnicoPasswd) {
        this.tecnicoPasswd = tecnicoPasswd;
    }
    public Roles getTecnicoRol() {
        return tecnicoRol;
    }
    public void setTecnicoRol(Roles tecnicoRol) {
        this.tecnicoRol = tecnicoRol;
    }
    public String getTecnicoNombre() {
        return tecnicoNombre;
    }
    public void setTecnicoNombre(String tecnicoNombre) {
        this.tecnicoNombre = tecnicoNombre;
    }
    public String getTecnicoApellidos() {
        return tecnicoApellidos;
    }
    public void setTecnicoApellidos(String tecnicoApellidos) {
        this.tecnicoApellidos = tecnicoApellidos;
    }
    public List<Comentario> getComentarios() {
        return comentarios;
    }
    public void setComentarios(List<Comentario> comentarios) {
        this.comentarios = comentarios;
    }
    public List<HistorialEstado> getHistorialEstados() {
        return historialEstados;
    }
    public void setHistorialEstados(List<HistorialEstado> historialEstados) {
        this.historialEstados = historialEstados;
    }

    public EstadoIncidencia getEstadoActual() {
        return estadoActual;
    }

    public void setEstadoActual(EstadoIncidencia estadoActual) {
        this.estadoActual = estadoActual;
    }

    public LocalDateTime getUltimaModificacion() {
        return ultimaModificacion;
    }

    public void setUltimaModificacion(LocalDateTime ultimaModificacion) {
        this.ultimaModificacion = ultimaModificacion;
    }
}
