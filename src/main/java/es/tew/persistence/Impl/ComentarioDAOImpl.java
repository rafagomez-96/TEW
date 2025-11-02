package es.tew.persistence.Impl;

import java.sql.Timestamp;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import es.tew.model.Comentario;
import es.tew.persistence.DAO.ComentarioDAO;
import es.tew.persistence.Utils.DBHelper;

public class ComentarioDAOImpl implements ComentarioDAO {

    private static final String TABLE_NAME = "COMENTARIOS";

    /* ======================================================================
     *
     *     BASIC CRUD OPERATIONS
     * 
     * ====================================================================== 
    */

    @Override
    public void save(Comentario data)
    {
        // Insert a new Comentario record into the database
        DBHelper.execute(con -> {
            try (
                PreparedStatement ps = con.prepareStatement(
                "INSERT INTO " + TABLE_NAME + " (INCIDENCIA, AUTOR, FECHA, MENSAJE) VALUES (?, ?, ?, ?)"
                );
            ) {
                ps.setInt(1, data.getIncidencia());
                ps.setString(2, data.getAutor());
                ps.setTimestamp(3, java.sql.Timestamp.valueOf(data.getFecha()));
                ps.setString(4, data.getMensaje());

                ps.executeUpdate();
                return null;
            }
        });
    }

    @Override
    public void update(Comentario data)
    {
        // Update an existing Comentario record in the database
        DBHelper.execute(con -> {
            try (
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE " + TABLE_NAME + " SET INCIDENCIA = ?, AUTOR = ?, FECHA = ?, MENSAJE = ? WHERE ID = ?"
                );
            ) {
                ps.setInt(1, data.getIncidencia());
                ps.setString(2, data.getAutor());
                ps.setTimestamp(3, java.sql.Timestamp.valueOf(data.getFecha()));
                ps.setString(4, data.getMensaje());
                ps.setInt(5, data.getId());

                ps.executeUpdate();
                return null;
            }
        });
    }

    @Override
    public void delete(Comentario data)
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
    public List<Comentario> getAll()
    {
        // Retrieve all Comentario records from the database
        List<Comentario> comentarios = DBHelper.executeQuery(con -> {
            List<Comentario> result = new ArrayList<>();
            try (
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM " + TABLE_NAME)
            ) {
                while (rs.next())
                {
                    Timestamp tmp = rs.getTimestamp("FECHA");
                    result.add(new Comentario(
                        rs.getInt("ID"),
                        rs.getInt("INCIDENCIA"),
                        rs.getString("AUTOR"),
                        tmp != null ? tmp.toLocalDateTime(): null,
                        rs.getString("MENSAJE")
                    ));
                }
            }
            return result;
        });

        // Return the list of Comentario objects
        return comentarios;
    }

    @Override
    public Optional<Comentario> getById(Object id) {
        return DBHelper.executeQuery(con -> {
            Comentario result = null;
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE DNI = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                pstmt.setObject(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        Timestamp tmp = rs.getTimestamp("FECHA");
                        result = new Comentario(
                            rs.getInt("ID"),
                            rs.getInt("INCIDENCIA"),
                            rs.getString("AUTOR"),
                            tmp != null ? tmp.toLocalDateTime(): null,
                            rs.getString("MENSAJE")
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
    public List<Comentario> getByIncidenciaId(int incidenciaId) {
        // Retrieve Comentario records for a specific INCIDENCIA from the database
        List<Comentario> comentarios = DBHelper.executeQuery(con -> {
            List<Comentario> result = new ArrayList<>();
            String sql = "SELECT * FROM " + TABLE_NAME + " WHERE INCIDENCIA = ?";
            
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setInt(1, incidenciaId);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Timestamp tmp = rs.getTimestamp("FECHA");
                        result.add(new Comentario(
                            rs.getInt("ID"),
                            rs.getInt("INCIDENCIA"),
                            rs.getString("AUTOR"),
                            tmp != null ? tmp.toLocalDateTime() : null,
                            rs.getString("MENSAJE")
                        ));
                    }
                }
            }
            return result;
        });

        return comentarios;
    }

}
