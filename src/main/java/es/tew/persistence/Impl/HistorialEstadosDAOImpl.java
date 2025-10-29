package es.tew.persistence.Impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import es.tew.model.HistorialEstado;
import es.tew.persistence.DAO.HistorialEstadoDAO;
import es.tew.persistence.Utils.DBHelper;

public class HistorialEstadosDAOImpl implements HistorialEstadoDAO {

    private static final String TABLE_NAME = "HISTORIALESTADOS";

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
                ps.setString(3, data.getEstadoAnterior());
                ps.setString(4, data.getEstadoNuevo());
            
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
                ps.setString(3, data.getEstadoAnterior());
                ps.setString(4, data.getEstadoNuevo());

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
                        rs.getString("ESTADO_ANTERIOR"),
                        rs.getString("ESTADO_NUEVO")
                    ));
                }
            }
            return result;
        });

        // Return the list of Comentario objects
        return comentarios;
    }

    @Override
    public List<HistorialEstado> getLatest() {
        // Retrieve the latest HistorialEstado record per incidencia
        List<HistorialEstado> historiales = DBHelper.executeQuery(con -> {
            List<HistorialEstado> result = new ArrayList<>();
            String query = """
                SELECT h.ID, h.INCIDENCIA, h.FECHA, h.ESTADO_ANTERIOR, h.ESTADO_NUEVO
                FROM PUBLIC.HISTORIALESTADOS h
                INNER JOIN (
                    SELECT INCIDENCIA, MAX(FECHA) AS MAX_FECHA
                    FROM PUBLIC.HISTORIALESTADOS
                    GROUP BY INCIDENCIA
                ) ult ON h.INCIDENCIA = ult.INCIDENCIA AND h.FECHA = ult.MAX_FECHA
            """;

            try (
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(query)
            ) {
                while (rs.next()) {
                    Timestamp tmp = rs.getTimestamp("FECHA");
                    result.add(new HistorialEstado(
                        rs.getInt("ID"),
                        rs.getInt("INCIDENCIA"),
                        tmp != null ? tmp.toLocalDateTime() : null,
                        rs.getString("ESTADO_ANTERIOR"),
                        rs.getString("ESTADO_NUEVO")
                    ));
                }
            }
            return result;
        });

        // Return the list of latest HistorialEstado objects
        return historiales;
    }
}
