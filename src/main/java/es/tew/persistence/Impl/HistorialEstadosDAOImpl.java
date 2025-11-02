package es.tew.persistence.Impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import es.tew.model.HistorialEstado;
import es.tew.model.HistorialEstado.EstadoIncidencia;
import es.tew.persistence.DAO.HistorialEstadoDAO;
import es.tew.persistence.Utils.DBHelper;

public class HistorialEstadosDAOImpl implements HistorialEstadoDAO {

    private static final String TABLE_NAME = "HISTORIALESTADOS";

    /* ======================================================================
     *
     *     BASIC CRUD OPERATIONS
     * 
     * ====================================================================== 
    */

    @Override
    public void save(HistorialEstado data)
    {
        // Insert a new Comentario record into the database
        DBHelper.execute(con -> {
            try (
                PreparedStatement ps = con.prepareStatement(
                "INSERT INTO " + TABLE_NAME + " (INCIDENCIA, FECHA, ESTADO_ANTERIOR, ESTADO_NUEVO) VALUES (?, ?, ?, ?)"
                );
            ) {
                ps.setInt(1, data.getIncidencia());
                ps.setTimestamp(2, java.sql.Timestamp.valueOf(data.getFecha()));
                ps.setString(3, data.getEstadoAnterior().toString());
                ps.setString(4, data.getEstadoNuevo().toString());
            
                ps.executeUpdate();
                return null;
            }
        });
    }

    @Override
    public void update(HistorialEstado data)
    {
        // Update an existing Comentario record in the database
        DBHelper.execute(con -> {
            try (
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE " + TABLE_NAME + " SET INCIDENCIA = ?, FECHA = ?, ESTADO_ANTERIOR = ?, ESTADO_NUEVO = ? WHERE ID = ?"
                );
            ) {
                ps.setInt(1, data.getIncidencia());
                ps.setTimestamp(2, java.sql.Timestamp.valueOf(data.getFecha()));
                ps.setString(3, data.getEstadoAnterior().toString());
                ps.setString(4, data.getEstadoNuevo().toString());

                ps.executeUpdate();
                return null;
            }
        });
    }

    @Override
    public void delete(HistorialEstado data)
    {
        // Delete a Comentario record from the database
        DBHelper.execute(con -> {
            try (
                PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM " + TABLE_NAME + " WHERE ID = ?"
                );
            ) {
                ps.setInt(1, data.getId());

                ps.executeUpdate();
                return null;
            }
        });
    }

    @Override
    public List<HistorialEstado> getAll()
    {
        // Retrieve all Comentario records from the database
        List<HistorialEstado> comentarios = DBHelper.executeQuery(con -> {
            List<HistorialEstado> result = new ArrayList<>();
            try (
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM " + TABLE_NAME)
            ) {
                while (rs.next()) {
                    Timestamp tmp = rs.getTimestamp("FECHA");
                    result.add(new HistorialEstado(
                        rs.getInt("ID"),
                        rs.getInt("INCIDENCIA"),
                        tmp != null ? tmp.toLocalDateTime(): null,
                        EstadoIncidencia.fromString(rs.getString("ESTADO_ANTERIOR")),
                        EstadoIncidencia.fromString(rs.getString("ESTADO_NUEVO"))
                    ));
                }
            }
            return result;
        });

        // Return the list of Comentario objects
        return comentarios;
    }

    @Override
    public Optional<HistorialEstado> getById(Object id) {
        return DBHelper.executeQuery(con -> {
            HistorialEstado result = null;
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE DNI = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                pstmt.setObject(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        Timestamp tmp = rs.getTimestamp("FECHA");
                        result = new HistorialEstado(
                            rs.getInt("ID"),
                            rs.getInt("INCIDENCIA"),
                            tmp != null ? tmp.toLocalDateTime(): null,
                            EstadoIncidencia.fromString(rs.getString("ESTADO_ANTERIOR")),
                            EstadoIncidencia.fromString(rs.getString("ESTADO_NUEVO"))
                        );
                    }
                }
            }
            return Optional.ofNullable(result);
        });
    }

    /* ======================================================================
     *
     *     OTHER OPERATIONS
     * 
     * ====================================================================== 
    */

    @Override
    public List<HistorialEstado> getByIncidenciaId(int historialEstadoId) {
        // Retrieve Comentario records for a specific INCIDENCIA from the database
        List<HistorialEstado> historialEstados = DBHelper.executeQuery(con -> {
            List<HistorialEstado> result = new ArrayList<>();
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE INCIDENCIA = ?";
            
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setInt(1, historialEstadoId);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Timestamp tmp = rs.getTimestamp("FECHA");
                        result.add(new HistorialEstado(
                            rs.getInt("ID"),
                            rs.getInt("INCIDENCIA"),
                            tmp != null ? tmp.toLocalDateTime(): null,
                            EstadoIncidencia.fromString(rs.getString("ESTADO_ANTERIOR")),
                            EstadoIncidencia.fromString(rs.getString("ESTADO_NUEVO"))
                        ));
                    }
                }
            }
            return result;
        });

        return historialEstados;
    }

    @Override
    public List<HistorialEstado> getByIncidenciaIdOrderedByFecha(int incidenciaId) {
        // Retrieve HistorialEstado records for a specific INCIDENCIA from the database, ordered by date
        List<HistorialEstado> historialEstados = DBHelper.executeQuery(con -> {
            List<HistorialEstado> result = new ArrayList<>();
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE INCIDENCIA = ? ORDER BY FECHA ASC";
            
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setInt(1, incidenciaId);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Timestamp tmp = rs.getTimestamp("FECHA");
                        result.add(new HistorialEstado(
                            rs.getInt("ID"),
                            rs.getInt("INCIDENCIA"),
                            tmp != null ? tmp.toLocalDateTime() : null,
                            EstadoIncidencia.fromString(rs.getString("ESTADO_ANTERIOR")),
                            EstadoIncidencia.fromString(rs.getString("ESTADO_NUEVO"))
                        ));
                    }
                }
            }
            return result;
        });

        return historialEstados;
    }
}
